package com.example.temuskill;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class ForgotPassActivity extends AppCompatActivity {
    @Override
    protected void onCreate (Bundle savedInstanceState) {
        super.onCreate (savedInstanceState);
        setContentView(R.layout.activity_forgotpass);

        Button btnText = findViewById(R.id.btnKode);
        btnText.setOnClickListener(v -> {
            Intent intent = new Intent(this, CekEmailActivity.class);
            startActivity(intent);
        });
    }
}