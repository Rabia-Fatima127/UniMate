package com.example.unimate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity extends AppCompatActivity {
    private EditText email, newPassword, confirmPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        email = findViewById(R.id.etResetEmail);
        newPassword = findViewById(R.id.etNewPassword);
        confirmPassword = findViewById(R.id.etConfirmNewPassword);
        findViewById(R.id.btnReset).setOnClickListener(v -> resetPasswordLocally());
    }

    private void resetPasswordLocally() {
        String enteredEmail = email.getText().toString().trim();
        String newPass = newPassword.getText().toString();
        String confirm = confirmPassword.getText().toString();

        if (!Patterns.EMAIL_ADDRESS.matcher(enteredEmail).matches()) {
            email.setError("Enter a valid email address");
            email.requestFocus();
            return;
        }
        if (newPass.length() < 8) {
            newPassword.setError("Use at least 8 characters");
            newPassword.requestFocus();
            return;
        }
        if (!newPass.equals(confirm)) {
            confirmPassword.setError("Passwords do not match");
            confirmPassword.requestFocus();
            return;
        }

        SharedPreferences prefs = getSharedPreferences("UniMateUser", MODE_PRIVATE);
        String savedEmail = prefs.getString("email", "");
        if (!enteredEmail.equalsIgnoreCase(savedEmail) || savedEmail.isEmpty()) {
            email.setError("No local account found for this email");
            email.requestFocus();
            return;
        }

        String salt = PasswordUtils.createSalt();
        prefs.edit().putString("password_salt", salt)
                .putString("password_hash", PasswordUtils.hash(newPass, salt))
                .remove("password")
                .putBoolean("isLoggedIn", false)
                .apply();

        Toast.makeText(this, "Password changed on this device. Please log in.", Toast.LENGTH_LONG).show();
        finish();
    }
}
