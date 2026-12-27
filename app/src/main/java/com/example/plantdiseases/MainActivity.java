package com.example.plantdiseases;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.ListenerRegistration;

import java.util.concurrent.atomic.AtomicInteger;

public class MainActivity extends AppCompatActivity {

    private FirebaseFirestore db;
    private String uid;
    private ListenerRegistration registration;
    private TextView tvFarmsCount, tvGhCount;
    private String shownLang;
    private TextView tvHello;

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

        getWindow().setStatusBarColor(getColor(R.color.white));
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(true);
        setContentView(R.layout.activity_main);

        shownLang = Lang.getLang(this);
        tvHello = findViewById(R.id.tvHello);


        ((TextView) findViewById(R.id.tvWelcome)).setText(Lang.get(this, Lang.WELCOME));
        ((TextView) findViewById(R.id.tvHello))
                .setText(Lang.get(this, Lang.HELLO) + ", " + Auth.getName(this));
        ((TextView) findViewById(R.id.tvBanner)).setText(Lang.get(this, Lang.BANNER));
        ((TextView) findViewById(R.id.tvMyFarms)).setText(Lang.get(this, Lang.MY_FARMS));
        ((TextView) findViewById(R.id.tvFarmsLabel)).setText(Lang.get(this, Lang.FARMS_COUNT));
        ((TextView) findViewById(R.id.tvGhLabel)).setText(Lang.get(this, Lang.GREENHOUSES));
        ((TextView) findViewById(R.id.tvQuick)).setText(Lang.get(this, Lang.QUICK));
        ((TextView) findViewById(R.id.tvAddFarm)).setText(Lang.get(this, Lang.ADD_FARM));
        ((TextView) findViewById(R.id.tvDiag)).setText(Lang.get(this, Lang.DIAGNOSTICS));
        ((TextView) findViewById(R.id.tvReminders)).setText(Lang.get(this, Lang.REMINDERS));
        ((TextView) findViewById(R.id.tvNoReminders)).setText(Lang.get(this, Lang.NO_REMINDERS));
        tvFarmsCount = findViewById(R.id.tvFarmsCount);
        tvGhCount = findViewById(R.id.tvGhCount);

        findViewById(R.id.cardFarms).setOnClickListener(v -> openFarms(false));
        findViewById(R.id.cardAddFarm).setOnClickListener(v -> openFarms(true));
        findViewById(R.id.cardDiag).setOnClickListener(v -> soon());
        findViewById(R.id.btnProfile).setOnClickListener(v -> showProfile());

        NavBar.setup(this, R.id.nav_home);
    }

    @Override
    protected void onStart() {
        super.onStart();
        if (shownLang != null && !shownLang.equals(Lang.getLang(this))) {
            recreate();
            return;
        }
        if (tvHello != null) {
            tvHello.setText(Lang.get(this, Lang.HELLO) + ", " + Auth.getName(this));
        }

        if (db == null) return;
        registration = db.collection("farms")
                .whereEqualTo("ownerId", uid)
                .addSnapshotListener((snap, e) -> {
                    if (e != null || snap == null) return;
                    tvFarmsCount.setText(String.valueOf(snap.size()));
                    countGreenhouses(snap.getDocuments());
                });
    }

    @Override
    protected void onStop() {
        super.onStop();
        if (registration != null) registration.remove();
    }

    private void countGreenhouses(java.util.List<DocumentSnapshot> farms) {
        if (farms.isEmpty()) {
            tvGhCount.setText("0");
            return;
        }
        AtomicInteger total = new AtomicInteger(0);
        AtomicInteger pending = new AtomicInteger(farms.size());
        for (DocumentSnapshot f : farms) {
            db.collection("farms").document(f.getId()).collection("greenhouses").get()
                    .addOnCompleteListener(t -> {
                        if (t.isSuccessful() && t.getResult() != null) {
                            total.addAndGet(t.getResult().size());
                        }
                        if (pending.decrementAndGet() == 0) {
                            tvGhCount.setText(String.valueOf(total.get()));
                        }
                    });
        }
    }

    private void openFarms(boolean add) {
        Intent i = new Intent(this, FarmsActivity.class);
        i.putExtra("add", add);
        startActivity(i);
    }

    private void soon() {
        Toast.makeText(this, Lang.get(this, Lang.SOON), Toast.LENGTH_SHORT).show();
    }

    private void showProfile() {
        startActivity(new Intent(this, ProfileActivity.class));
    }
}