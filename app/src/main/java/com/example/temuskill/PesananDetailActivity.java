package com.example.temuskill;

import android.os.Bundle;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class PesananDetailActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesanan_detail);

        ImageView detailImage = findViewById(R.id.detailImage);

        int imgRes = getIntent().getIntExtra("detailImage", 0);

        if (imgRes != 0) {
            detailImage.setBackgroundResource(imgRes);
        }
    }
}