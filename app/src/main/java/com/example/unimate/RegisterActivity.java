package com.example.unimate;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Patterns;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    private EditText name, email, password, confirmPassword;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        name = findViewById(R.id.etName);
        email = findViewById(R.id.etRegEmail);
        password = findViewById(R.id.etRegPassword);
        confirmPassword = findViewById(R.id.etConfirmPassword);

        findViewById(R.id.btnRegister).setOnClickListener(v -> registerUser());
    }

    private void registerUser() {
        String userName = name.getText().toString().trim();
        String userEmail = email.getText().toString().trim();
        String userPassword = password.getText().toString();
        String confirm = confirmPassword.getText().toString();

        if (userName.isEmpty()) { name.setError("Enter your name"); name.requestFocus(); return; }
        if (userEmail.isEmpty() || !Patterns.EMAIL_ADDRESS.matcher(userEmail).matches()) {
            email.setError("Enter a valid email address"); email.requestFocus(); return;
        }
        if (userPassword.length() < 8) {
            password.setError("Use at least 8 characters"); password.requestFocus(); return;
        }
        if (!userPassword.equals(confirm)) {
            confirmPassword.setError("Passwords do not match"); confirmPassword.requestFocus(); return;
        }

        String salt = PasswordUtils.createSalt();
        SharedPreferences prefs = getSharedPreferences("UniMateUser", MODE_PRIVATE);
        prefs.edit()
                .putString("name", userName)
                .putString("email", userEmail)
                .putString("password_salt", salt)
                .putString("password_hash", PasswordUtils.hash(userPassword, salt))
                .remove("password")
                .putBoolean("isLoggedIn", false)
                .apply();

        Toast.makeText(this, "Registration saved. Please log in.", Toast.LENGTH_SHORT).show();
        finish();
    }
}
