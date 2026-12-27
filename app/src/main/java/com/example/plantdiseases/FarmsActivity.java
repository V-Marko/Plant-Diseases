package com.example.plantdiseases;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FarmsActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private String uid;
    private FarmAdapter adapter;
    private TextView tvEmpty;
    private ListenerRegistration registration;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            startActivity(new Intent(this, WelcomeActivity.class));
            finish();
            return;
        }
        uid = user.getUid();
        db = FirebaseFirestore.getInstance();

        getWindow().setStatusBarColor(getColor(R.color.green_light));
        setContentView(R.layout.activity_farms);
        NavBar.setup(this, R.id.nav_farms);

        // Отступы только сверху и по бокам: нижний отступ меню добавляет само,
        // иначе под ним остаётся зелёная полоса
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.farmsRoot), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars()
                    | WindowInsetsCompat.Type.displayCutout());
            v.setPadding(bars.left, bars.top, bars.right, 0);
            return insets;
        });

        ((TextView) findViewById(R.id.tvHello))
                .setText(Lang.get(this, Lang.HELLO) + ", " + Auth.getName(this));
        ((TextView) findViewById(R.id.tvTitle)).setText(Lang.get(this, Lang.MY_FARMS));

        tvEmpty = findViewById(R.id.tvEmpty);
        tvEmpty.setText(Lang.get(this, Lang.NO_FARMS));

        TextView tvLogout = findViewById(R.id.tvLogout);
        tvLogout.setText(Lang.get(this, Lang.CANCEL).equals("Cancel") ? "Back"
                : Lang.getLang(this).equals("hy") ? "Հետ" : "Назад");
        tvLogout.setOnClickListener(v -> finish());

        adapter = new FarmAdapter(farm ->
                // Позже здесь откроем список теплиц хозяйства
                Toast.makeText(this, farm.name, Toast.LENGTH_SHORT).show());
        RecyclerView rv = findViewById(R.id.rvFarms);
        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        ExtendedFloatingActionButton fab = findViewById(R.id.fabAdd);
        fab.setText(Lang.get(this, Lang.ADD_FARM));
        fab.setOnClickListener(v -> showAddDialog());

        if (getIntent().getBooleanExtra("add", false)) showAddDialog();
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (db == null) return;
        registration = db.collection("farms")
                .whereEqualTo("ownerId", uid)
                .addSnapshotListener((snap, e) -> {
                    if (e != null || snap == null) return;
                    List<Farm> list = new ArrayList<>();
                    for (DocumentSnapshot d : snap.getDocuments()) {
                        list.add(new Farm(d.getId(),
                                d.getString("name"),
                                d.getString("location")));
                    }
                    adapter.setItems(list);
                    tvEmpty.setVisibility(list.isEmpty() ? View.VISIBLE : View.GONE);
                });
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (registration != null) registration.remove();
    }

    private void showAddDialog() {
        View view = LayoutInflater.from(this).inflate(R.layout.dialog_add_farm, null);
        TextInputLayout tilName = view.findViewById(R.id.tilFarmName);
        TextInputLayout tilLoc = view.findViewById(R.id.tilFarmLocation);
        TextInputEditText etName = view.findViewById(R.id.etFarmName);
        TextInputEditText etLoc = view.findViewById(R.id.etFarmLocation);
        tilName.setHint(Lang.get(this, Lang.FARM_NAME));
        tilLoc.setHint(Lang.get(this, Lang.FARM_LOCATION));

        androidx.appcompat.app.AlertDialog dialog = new MaterialAlertDialogBuilder(this)
                .setTitle(Lang.get(this, Lang.ADD_FARM))
                .setView(view)
                .setPositiveButton(Lang.get(this, Lang.SAVE), null)
                .setNegativeButton(Lang.get(this, Lang.CANCEL), null)
                .create();
        dialog.show();

        dialog.getButton(androidx.appcompat.app.AlertDialog.BUTTON_POSITIVE).setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String loc = etLoc.getText().toString().trim();
            tilName.setError(name.isEmpty() ? Lang.get(this, Lang.ERR_EMPTY) : null);
            tilLoc.setError(loc.isEmpty() ? Lang.get(this, Lang.ERR_EMPTY) : null);
            if (name.isEmpty() || loc.isEmpty()) return;

            Map<String, Object> farm = new HashMap<>();
            farm.put("ownerId", uid);
            farm.put("name", name);
            farm.put("location", loc);
            farm.put("createdAt", FieldValue.serverTimestamp());


            db.collection("farms").add(farm)
                    .addOnFailureListener(e -> {
                        android.util.Log.e("FARM", "add failed", e);
                        Toast.makeText(this, e.getMessage(), Toast.LENGTH_LONG).show();
                    });
            dialog.dismiss();
        });
    }
}