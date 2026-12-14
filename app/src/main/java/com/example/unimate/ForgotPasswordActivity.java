package com.example.unimate;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPasswordActivity
        extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_forgot_password);

        findViewById(R.id.btnReset)
                .setOnClickListener(v ->

                        Toast.makeText(
                                this,
                                "Password Reset Link Sent",
                                Toast.LENGTH_SHORT).show());
    }
}