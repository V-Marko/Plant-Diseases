package com.example.plantdiseases;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.firebase.FirebaseNetworkException;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthUserCollisionException;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    private TextInputLayout tilName, tilEmail, tilPassword, tilConfirm;
    private TextInputEditText etName, etEmail, etPassword, etConfirm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(getColor(R.color.green_light));
        setContentView(R.layout.activity_register);

        tilName = findViewById(R.id.tilName);
        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        tilConfirm = findViewById(R.id.tilConfirm);
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        etConfirm = findViewById(R.id.etConfirm);

        ((TextView) findViewById(R.id.tvTitle)).setText(Lang.get(this, Lang.REGISTER));
        ((TextView) findViewById(R.id.tvHint)).setText(Lang.get(this, Lang.REG_HINT));
        tilName.setHint(Lang.get(this, Lang.FULL_NAME));
        tilEmail.setHint(Lang.get(this, Lang.EMAIL));
        tilPassword.setHint(Lang.get(this, Lang.PASSWORD));
        tilConfirm.setHint(Lang.get(this, Lang.CONFIRM_PASSWORD));

        MaterialButton btn = findViewById(R.id.btnRegister);
        btn.setText(Lang.get(this, Lang.REGISTER));

        TextView goLogin = findViewById(R.id.tvGoLogin);
        goLogin.setText(Lang.get(this, Lang.HAVE_ACCOUNT));

        btn.setOnClickListener(v -> doRegister());
        goLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    private void doRegister() {
        tilName.setError(null);
        tilEmail.setError(null);
        tilPassword.setError(null);
        tilConfirm.setError(null);

        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String pass = etPassword.getText().toString();
        String confirm = etConfirm.getText().toString();

        boolean ok = true;
        if (name.isEmpty()) {
            tilName.setError(Lang.get(this, Lang.ERR_EMPTY));
            ok = false;
        }
        if (email.isEmpty()) {
            tilEmail.setError(Lang.get(this, Lang.ERR_EMPTY));
            ok = false;
        } else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            tilEmail.setError(Lang.get(this, Lang.ERR_EMAIL));
            ok = false;
        }
        if (pass.length() < 6) {
            tilPassword.setError(Lang.get(this, Lang.ERR_PASS_SHORT));
            ok = false;
        }
        if (!pass.equals(confirm)) {
            tilConfirm.setError(Lang.get(this, Lang.ERR_PASS_MATCH));
            ok = false;
        }
        if (!ok) return;

        MaterialButton btn = findViewById(R.id.btnRegister);
        btn.setEnabled(false);

        FirebaseAuth auth = FirebaseAuth.getInstance();
        auth.createUserWithEmailAndPassword(email, pass)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful() && auth.getCurrentUser() != null) {
                        UserProfileChangeRequest profile = new UserProfileChangeRequest.Builder()
                                .setDisplayName(name)
                                .build();
                        auth.getCurrentUser().updateProfile(profile)
                                .addOnCompleteListener(t -> {
                                    Map<String, Object> user = new HashMap<>();
                                    user.put("name", name);
                                    user.put("email", email);
                                    user.put("role", "farmer");
                                    user.put("createdAt", FieldValue.serverTimestamp());

                                    FirebaseFirestore.getInstance()
                                            .collection("users")
                                            .document(auth.getCurrentUser().getUid())
                                            .set(user)
                                            .addOnCompleteListener(t2 -> goToMain());
                                });
                    } else {
                        btn.setEnabled(true);
                        Exception e = task.getException();
                        if (e instanceof FirebaseAuthUserCollisionException) {
                            tilEmail.setError(Lang.get(this, Lang.ERR_EMAIL_EXISTS));
                        } else if (e instanceof FirebaseNetworkException) {
                            tilEmail.setError(Lang.get(this, Lang.ERR_NETWORK));
                        } else {
                            tilEmail.setError(Lang.get(this, Lang.ERR_GENERIC));
                        }
                    }
                });
    }

    private void goToMain() {
        Toast.makeText(this, Lang.get(this, Lang.REG_OK), Toast.LENGTH_SHORT).show();
        Intent i = new Intent(this, MainActivity.class);
        i.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(i);
    }
}