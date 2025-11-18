package com.example.temuskill;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class PesananActivity extends AppCompatActivity {

    FrameLayout selectedFilter = null;
    FrameLayout semuaTag, aktifTag, selesaiTag, batalTag;
    GridLayout pesananGrid;

    List<PesananItem> allItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pesanan);

        semuaTag = findViewById(R.id.semuaTag);
        aktifTag = findViewById(R.id.aktifTag);
        selesaiTag = findViewById(R.id.selesaiTag);
        batalTag = findViewById(R.id.batalTag);
        pesananGrid = findViewById(R.id.pesananCard);

        // ✔ Correct dummy data (card & detail images)
        allItems.add(new PesananItem(
                1,
                R.drawable.pesanan_aktif,
                R.drawable.detail_aktif,
                "aktif"
        ));

        allItems.add(new PesananItem(
                2,
                R.drawable.pesanan_selesai,
                R.drawable.detail_selesai,
                "selesai"
        ));

        allItems.add(new PesananItem(
                3,
                R.drawable.pesanan_batal,
                R.drawable.detail_batal,
                "batal"
        ));

        populateGrid(allItems);

        View.OnClickListener filterClickListener = v -> {
            if (selectedFilter != null) resetFilterBackground(selectedFilter);

            selectedFilter = (FrameLayout) v;
            changeToSelectedBackground(selectedFilter);

            String filter = "all";
            if (v.getId() == R.id.aktifTag) filter = "aktif";
            else if (v.getId() == R.id.selesaiTag) filter = "selesai";
            else if (v.getId() == R.id.batalTag) filter = "batal";

            filterGridByCategory(filter);
        };

        semuaTag.setOnClickListener(filterClickListener);
        aktifTag.setOnClickListener(filterClickListener);
        selesaiTag.setOnClickListener(filterClickListener);
        batalTag.setOnClickListener(filterClickListener);
    }

    private void populateGrid(List<PesananItem> items) {
        pesananGrid.removeAllViews();

        for (PesananItem item : items) {

            ImageView img = new ImageView(this);
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();

            params.width = GridLayout.LayoutParams.MATCH_PARENT;
            params.height = 400;
            params.setMargins(0, 8, 0, 8);

            img.setLayoutParams(params);
            img.setScaleType(ImageView.ScaleType.CENTER_CROP);

            // ✔ FIX: Use cardImageRes
            img.setBackgroundResource(item.cardImageRes);

            img.setOnClickListener(v -> {
                Intent intent = new Intent(PesananActivity.this, PesananDetailActivity.class);
                intent.putExtra("detailImage", item.detailImageRes);
                startActivity(intent);
            });

            pesananGrid.addView(img);
        }
    }

    private void filterGridByCategory(String category) {
        if (category.equals("all")) {
            populateGrid(allItems);
            return;
        }

        List<PesananItem> filteredList = new ArrayList<>();
        for (PesananItem item : allItems) {
            if (item.category.equals(category)) filteredList.add(item);
        }

        populateGrid(filteredList);
    }

    private void resetFilterBackground(FrameLayout layout) {
        if (layout.getId() == R.id.semuaTag)
            layout.setBackgroundResource(R.drawable.tag_semua);
        else if (layout.getId() == R.id.aktifTag)
            layout.setBackgroundResource(R.drawable.tag_aktif);
        else if (layout.getId() == R.id.selesaiTag)
            layout.setBackgroundResource(R.drawable.tag_selesai);
        else if (layout.getId() == R.id.batalTag)
            layout.setBackgroundResource(R.drawable.tag_batal);
    }

    private void changeToSelectedBackground(FrameLayout layout) {
        if (layout.getId() == R.id.semuaTag)
            layout.setBackgroundResource(R.drawable.tag_semua_selected);
        else if (layout.getId() == R.id.aktifTag)
            layout.setBackgroundResource(R.drawable.tag_aktif_selected);
        else if (layout.getId() == R.id.selesaiTag)
            layout.setBackgroundResource(R.drawable.tag_selesai_selected);
        else if (layout.getId() == R.id.batalTag)
            layout.setBackgroundResource(R.drawable.tag_batal_selected);
    }

    static class PesananItem {
        int id;
        int cardImageRes;
        int detailImageRes;
        String category;

        public PesananItem(int id, int cardImageRes, int detailImageRes, String category) {
            this.id = id;
            this.cardImageRes = cardImageRes;
            this.detailImageRes = detailImageRes;
            this.category = category;
        }
    }
}