package com.example.unimate;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    EditText email,password;
    Button login;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        email=findViewById(R.id.etEmail);
        password=findViewById(R.id.etPassword);

        login=findViewById(R.id.btnLogin);

        login.setOnClickListener(v -> {

            String em=email.getText().toString();
            String pass=password.getText().toString();

            if(em.isEmpty()){
                email.setError("Enter Email");
                return;
            }

            if(pass.isEmpty()){
                password.setError("Enter Password");
                return;
            }

            startActivity(new Intent(
                    LoginActivity.this,
                    DashboardActivity.class));
        });

        findViewById(R.id.tvRegister)
                .setOnClickListener(v ->

                        startActivity(
                                new Intent(
                                        this,
                                        RegisterActivity.class)));

        findViewById(R.id.tvForgot)
                .setOnClickListener(v ->

                        startActivity(
                                new Intent(
                                        this,
                                        ForgotPasswordActivity.class)));
    }
}