package com.example.plantdiseases;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;

public class WelcomeActivity extends AppCompatActivity {

    private TextView langHy, langRu, langEn, tvSubtitle;
    private MaterialButton btnLogin, btnRegister;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Auth.isLoggedIn(this)) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }

        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        getWindow().setStatusBarColor(Color.TRANSPARENT);
        getWindow().setNavigationBarColor(Color.WHITE);
        WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView())
                .setAppearanceLightNavigationBars(true);

        setContentView(R.layout.activity_welcome);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.root), (v, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(0, bars.top, 0, bars.bottom);
            return insets;
        });

        tvSubtitle = findViewById(R.id.tvSubtitle);
        btnLogin = findViewById(R.id.btnLogin);
        btnRegister = findViewById(R.id.btnRegister);
        langHy = findViewById(R.id.langHy);
        langRu = findViewById(R.id.langRu);
        langEn = findViewById(R.id.langEn);

        btnLogin.setOnClickListener(v ->
                startActivity(new Intent(this, LoginActivity.class)));
        btnRegister.setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));

        langHy.setOnClickListener(v -> changeLanguage("hy"));
        langRu.setOnClickListener(v -> changeLanguage("ru"));
        langEn.setOnClickListener(v -> changeLanguage("en"));

        applyLanguage();
    }

    private void changeLanguage(String code) {
        Lang.setLang(this, code);
        applyLanguage();
    }

    private void applyLanguage() {
        tvSubtitle.setText(Lang.get(this, Lang.SUBTITLE));
        btnLogin.setText(Lang.get(this, Lang.LOGIN));
        btnRegister.setText(Lang.get(this, Lang.REGISTER));

        String current = Lang.getLang(this);
        select(langHy, current.equals("hy"));
        select(langRu, current.equals("ru"));
        select(langEn, current.equals("en"));
    }

    private void select(TextView chip, boolean selected) {
        chip.setBackgroundResource(selected ? R.drawable.bg_lang_selected : R.drawable.bg_lang_normal);
        chip.setTypeface(null, selected ? Typeface.BOLD : Typeface.NORMAL);
    }
}