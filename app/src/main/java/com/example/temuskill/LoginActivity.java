package com.example.temuskill;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {
    @Override
    protected void onCreate (Bundle savedInstanceState) {
        super.onCreate (savedInstanceState);
        setContentView(R.layout.activity_login);

        Button btnLogin = findViewById(R.id.btnMasukLogin);
        Button btnText = findViewById(R.id.forgotPass);

        btnLogin.setOnClickListener( v -> {
            Intent intent = new Intent(this, MainActivity.class);
            startActivity(intent);
        });

        btnText.setOnClickListener(v -> {
            Intent intent = new Intent(this, ForgotPassActivity.class);
            startActivity(intent);
        });
    }
}