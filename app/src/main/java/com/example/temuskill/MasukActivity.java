package com.example.temuskill;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.appcompat.app.AppCompatActivity;

public class MasukActivity extends AppCompatActivity {
    ImageButton masukBtn, daftarBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_masuk);

        masukBtn = findViewById(R.id.btnMasuk);
        daftarBtn = findViewById(R.id.btnDaftar);

        masukBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick (View v) {
                Intent intent = new Intent(MasukActivity.this, LoginActivity.class);
                startActivity(intent);
            };
        });

        daftarBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick (View v) {
                Intent intent = new Intent(MasukActivity.this, DaftarActivity.class);
                startActivity(intent);
            };
        })
    ;}
}
