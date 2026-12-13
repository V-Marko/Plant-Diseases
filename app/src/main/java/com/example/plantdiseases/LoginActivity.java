package com.example.plantdiseases;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthInvalidCredentialsException;
import com.google.firebase.auth.FirebaseAuthInvalidUserException;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail, tilPassword;
    private TextInputEditText etEmail, etPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(getColor(R.color.green_light));
        setContentView(R.layout.activity_login);

        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);

        ((TextView) findViewById(R.id.tvTitle)).setText(Lang.get(this, Lang.LOGIN));
        ((TextView) findViewById(R.id.tvHint)).setText(Lang.get(this, Lang.LOGIN_HINT));
        tilEmail.setHint(Lang.get(this, Lang.EMAIL));
        tilPassword.setHint(Lang.get(this, Lang.PASSWORD));

        MaterialButton btnLogin = findViewById(R.id.btnLogin);
        btnLogin.setText(Lang.get(this, Lang.LOGIN));

        TextView goRegister = findViewById(R.id.tvGoRegister);
        goRegister.setText(Lang.get(this, Lang.NO_ACCOUNT));

        btnLogin.setOnClickListener(v -> doLogin());
        goRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
            finish();
        });
    }

    private void doLogin() {
        tilEmail.setError(null);
        tilPassword.setError(null);

        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString();

        boolean ok = true;
        if (email.isEmpty()) {
            tilEmail.setError(Lang.get(this, Lang.ERR_EMPTY));
            ok = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError(Lang.get(this, Lang.ERR_EMAIL));
            ok = false;
        }
        if (pass.isEmpty()) {
            tilPassword.setError(Lang.get(this, Lang.ERR_EMPTY));
            ok = false;
        }
        if (!ok) return;

        MaterialButton btn = findViewById(R.id.btnLogin);
        btn.setEnabled(false);

        FirebaseAuth.getInstance()
                .signInWithEmailAndPassword(email, pass)
                .addOnCompleteListener(task -> {
                    btn.setEnabled(true);
                    if (task.isSuccessful()) {
                        Intent i = new Intent(this, MainActivity.class);
                        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                        startActivity(i);
                    } else {
                        Exception e = task.getException();
                        if (e instanceof FirebaseAuthInvalidUserException
                                || e instanceof FirebaseAuthInvalidCredentialsException) {
                            tilPassword.setError(Lang.get(this, Lang.ERR_WRONG));
                        } else if (e instanceof FirebaseNetworkException) {
                            tilPassword.setError(Lang.get(this, Lang.ERR_NETWORK));
                        } else {
                            tilPassword.setError(Lang.get(this, Lang.ERR_GENERIC));
                        }
                    }
                });
    }
}