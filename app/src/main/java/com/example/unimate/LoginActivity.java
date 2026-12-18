package com.example.unimate;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    private EditText email, password;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email = findViewById(R.id.etEmail);
        password = findViewById(R.id.etPassword);

        findViewById(R.id.btnLogin).setOnClickListener(v -> login());
        findViewById(R.id.tvRegister).setOnClickListener(v ->
                startActivity(new Intent(this, RegisterActivity.class)));
        findViewById(R.id.tvForgot).setOnClickListener(v ->
                startActivity(new Intent(this, ForgotPasswordActivity.class)));
    }

    private void login() {
        String enteredEmail = email.getText().toString().trim();
        String enteredPassword = password.getText().toString();

        if (enteredEmail.isEmpty()) {
            email.setError("Enter your email");
            email.requestFocus();
            return;
        }
        if (!Patterns.EMAIL_ADDRESS.matcher(enteredEmail).matches()) {
            email.setError("Enter a valid email address");
            email.requestFocus();
            return;
        }
        if (enteredPassword.isEmpty()) {
            password.setError("Enter your password");
            password.requestFocus();
            return;
        }

        SharedPreferences prefs = getSharedPreferences("UniMateUser", MODE_PRIVATE);
        String savedEmail = prefs.getString("email", "");
        boolean valid = false;

        if (enteredEmail.equalsIgnoreCase(savedEmail)) {
            String savedHash = prefs.getString("password_hash", "");
            String salt = prefs.getString("password_salt", "");

            if (!savedHash.isEmpty() && !salt.isEmpty()) {
                valid = PasswordUtils.verify(enteredPassword, salt, savedHash);
            } else {
                // One-time compatibility for accounts created by the previous project version.
                String oldPassword = prefs.getString("password", "");
                if (!oldPassword.isEmpty() && enteredPassword.equals(oldPassword)) {
                    String newSalt = PasswordUtils.createSalt();
                    prefs.edit().putString("password_salt", newSalt)
                            .putString("password_hash", PasswordUtils.hash(enteredPassword, newSalt))
                            .remove("password").apply();
                    valid = true;
                }
            }
        }

        if (valid) {
            SessionManager.setLoggedIn(this, true);
            Intent intent = new Intent(this, DashboardActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Invalid email or password", Toast.LENGTH_SHORT).show();
        }
    }
}
