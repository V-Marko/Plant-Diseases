package com.example.plantdiseases;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;

import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.firestore.FirebaseFirestore;


import android.Manifest;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.core.content.ContextCompat;
import com.google.android.material.materialswitch.MaterialSwitch;


public class ProfileActivity extends AppCompatActivity {

    private FirebaseUser user;
    private TextView tvName, tvInitial;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        user = FirebaseAuth.getInstance().getCurrentUser();
        if (user == null) {
            startActivity(new Intent(this, WelcomeActivity.class));
            finish();
            return;
        }

        getWindow().setStatusBarColor(getColor(R.color.white));
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightStatusBars(true);
        setContentView(R.layout.activity_profile);
        NavBar.setup(this, R.id.nav_profile);

        // Тексты
        ((TextView) findViewById(R.id.tvTitle)).setText(Lang.get(this, Lang.NAV_PROFILE));
        ((TextView) findViewById(R.id.tvLangTitle)).setText(Lang.get(this, Lang.LANGUAGE));
        ((TextView) findViewById(R.id.tvAccount)).setText(Lang.get(this, Lang.ACCOUNT));
        ((TextView) findViewById(R.id.tvRowName)).setText(Lang.get(this, Lang.EDIT_NAME));
        ((TextView) findViewById(R.id.tvRowPassword)).setText(Lang.get(this, Lang.CHANGE_PASSWORD));
        ((TextView) findViewById(R.id.tvRowLogout)).setText(Lang.get(this, Lang.LOGOUT));

        ((TextView) findViewById(R.id.tvNotifTitle)).setText(Lang.get(this, Lang.NOTIFICATIONS));
        ((TextView) findViewById(R.id.tvWateringTitle)).setText(Lang.get(this, Lang.NOTIF_WATERING));
        ((TextView) findViewById(R.id.tvWateringSub)).setText(Lang.get(this, Lang.NOTIF_WATERING_SUB));
        ((TextView) findViewById(R.id.tvRowAbout)).setText(Lang.get(this, Lang.ABOUT));

        bindSwitch(findViewById(R.id.swWatering), Notif.WATERING);
        findViewById(R.id.rowAbout).setOnClickListener(v -> showAbout());


        tvName = findViewById(R.id.tvName);
        tvInitial = findViewById(R.id.tvInitial);
        ((TextView) findViewById(R.id.tvEmail)).setText(user.getEmail());
        showName();

        // Язык
        TextView langHy = findViewById(R.id.langHy);
        TextView langRu = findViewById(R.id.langRu);
        TextView langEn = findViewById(R.id.langEn);
        String cur = Lang.getLang(this);
        select(langHy, cur.equals("hy"));
        select(langRu, cur.equals("ru"));
        select(langEn, cur.equals("en"));
        langHy.setOnClickListener(v -> changeLang("hy"));
        langRu.setOnClickListener(v -> changeLang("ru"));
        langEn.setOnClickListener(v -> changeLang("en"));

        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.rowName).setOnClickListener(v -> showNameDialog());
        findViewById(R.id.rowPassword).setOnClickListener(v -> sendPasswordReset());
        findViewById(R.id.rowLogout).setOnClickListener(v -> confirmLogout());
    }
    private void bindSwitch(MaterialSwitch sw, String key) {
        sw.setChecked(Notif.get(this, key));
        sw.setOnCheckedChangeListener((b, checked) -> {
            Notif.set(this, key, checked);
            if (checked && !hasNotifPermission()) {
                pendingSwitch = sw;
                permLauncher.launch(Manifest.permission.POST_NOTIFICATIONS);
            }
        });
    }

    private boolean hasNotifPermission() {
        return Build.VERSION.SDK_INT < 33
                || ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                == PackageManager.PERMISSION_GRANTED;
    }

    private void showAbout() {
        String version = "1.0";
        try {
            version = getPackageManager().getPackageInfo(getPackageName(), 0).versionName;
        } catch (Exception ignored) { }

        new MaterialAlertDialogBuilder(this)
                .setTitle(getString(R.string.app_name))
                .setMessage(Lang.get(this, Lang.VERSION) + ": " + version + "\n\n"
                        + Lang.get(this, Lang.ABOUT_TEXT))
                .setPositiveButton(Lang.get(this, Lang.CLOSE), null)
                .show();
    }

    private MaterialSwitch pendingSwitch;


    private final ActivityResultLauncher<String> permLauncher =
            registerForActivityResult(new ActivityResultContracts.RequestPermission(), granted -> {
                if (!granted && pendingSwitch != null) {
                    pendingSwitch.setChecked(false); // и сохранится как «выключено»
                    Toast.makeText(this, Lang.get(this, Lang.NOTIF_DENIED), Toast.LENGTH_LONG).show();
                    Intent i = new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS)
                            .putExtra(Settings.EXTRA_APP_PACKAGE, getPackageName());
                    startActivity(i);
                }
                pendingSwitch = null;
            });
    private void showName() {
        String name = Auth.getName(this);
        tvName.setText(name);
        tvInitial.setText(name.substring(0, 1));
    }

    private void select(TextView chip, boolean selected) {
        chip.setBackgroundResource(selected ? R.drawable.bg_lang_selected : R.drawable.bg_lang_normal);
        chip.setTypeface(null, selected ? Typeface.BOLD : Typeface.NORMAL);
    }

    private void changeLang(String code) {
        if (code.equals(Lang.getLang(this))) return;
        Lang.setLang(this, code);
        recreate(); // экран перерисуется на новом языке
    }

    private void showNameDialog() {
        EditText et = new EditText(this);
        et.setText(user.getDisplayName());
        et.setSingleLine(true);
        FrameLayout box = new FrameLayout(this);
        int p = (int) (24 * getResources().getDisplayMetrics().density);
        box.setPadding(p, p / 2, p, 0);
        box.addView(et);

        new MaterialAlertDialogBuilder(this)
                .setTitle(Lang.get(this, Lang.EDIT_NAME))
                .setView(box)
                .setPositiveButton(Lang.get(this, Lang.SAVE), (d, w) -> {
                    String name = et.getText().toString().trim();
                    if (!name.isEmpty()) saveName(name);
                })
                .setNegativeButton(Lang.get(this, Lang.CANCEL), null)
                .show();
    }

    private void saveName(String name) {
        UserProfileChangeRequest req = new UserProfileChangeRequest.Builder()
                .setDisplayName(name).build();
        user.updateProfile(req).addOnCompleteListener(t -> {
            if (t.isSuccessful()) {
                showName();
                FirebaseFirestore.getInstance().collection("users")
                        .document(user.getUid()).update("name", name);
                Toast.makeText(this, Lang.get(this, Lang.NAME_SAVED), Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, Lang.get(this, Lang.ERR_GENERIC), Toast.LENGTH_LONG).show();
            }
        });
    }

    private void sendPasswordReset() {
        String email = user.getEmail();
        if (email == null) return;
        FirebaseAuth.getInstance().sendPasswordResetEmail(email)
                .addOnCompleteListener(t -> Toast.makeText(this,
                        Lang.get(this, t.isSuccessful() ? Lang.RESET_SENT : Lang.ERR_GENERIC),
                        Toast.LENGTH_LONG).show());
    }

    private void confirmLogout() {
        new MaterialAlertDialogBuilder(this)
                .setTitle(Lang.get(this, Lang.LOGOUT_CONFIRM))
                .setPositiveButton(Lang.get(this, Lang.LOGOUT), (d, w) -> {
                    Auth.logout(this);
                    Intent i = new Intent(this, WelcomeActivity.class);
                    i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(i);
                })
                .setNegativeButton(Lang.get(this, Lang.CANCEL), null)
                .show();
    }
}