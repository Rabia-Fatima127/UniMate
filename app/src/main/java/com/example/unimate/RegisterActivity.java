package com.example.unimate;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        findViewById(R.id.btnRegister)
                .setOnClickListener(v ->

                        Toast.makeText(
                                this,
                                "Registration Successful",
                                Toast.LENGTH_SHORT).show());
    }
}