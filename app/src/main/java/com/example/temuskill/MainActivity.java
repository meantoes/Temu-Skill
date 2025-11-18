package com.example.temuskill;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    FrameLayout semuaTag, servisTag, kriyaTag, makananTag, kebersihanTag, perkebunanTag, pendidikanTag;
    FrameLayout selectedFilter = null;
    GridLayout jasaGrid;

    // 🟩 Data
    List<ServiceItem> allItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ImageButton pesananBtn = findViewById(R.id.pesananBtn);
        pesananBtn.setOnClickListener( v -> {
            Intent intent = new Intent(this, PesananActivity.class);
            startActivity(intent);
        });

        // 🧩 Bind UI elements
        semuaTag = findViewById(R.id.semuaTag);
        servisTag = findViewById(R.id.servisTag);
        kriyaTag = findViewById(R.id.kriyaTag);
        makananTag = findViewById(R.id.makananTag);
        kebersihanTag = findViewById(R.id.kebersihanTag);
        perkebunanTag = findViewById(R.id.perkebunanTag);
        pendidikanTag = findViewById(R.id.pendidikanTag);
        jasaGrid = findViewById(R.id.jasaGrid);

        // 🧩 Add your data
        allItems.add(new ServiceItem(R.drawable.makanan3, "makanan"));
        allItems.add(new ServiceItem(R.drawable.pendidikan3, "pendidikan"));
        allItems.add(new ServiceItem(R.drawable.kriya2, "kriya"));
        allItems.add(new ServiceItem(R.drawable.makanan4, "makanan"));
        allItems.add(new ServiceItem(R.drawable.perkebunan2, "perkebunan"));
        allItems.add(new ServiceItem(R.drawable.pendidikan4, "pendidikan"));
        allItems.add(new ServiceItem(R.drawable.servis3, "servis"));
        allItems.add(new ServiceItem(R.drawable.kebersihan3, "kebersihan"));
        allItems.add(new ServiceItem(R.drawable.servis4, "servis"));
        allItems.add(new ServiceItem(R.drawable.kebersihan4, "kebersihan"));
        allItems.add(new ServiceItem(R.drawable.perkebunan3, "perkebunan"));
        allItems.add(new ServiceItem(R.drawable.makanan1, "makanan"));
        allItems.add(new ServiceItem(R.drawable.pendidikan2, "pendidikan"));
        allItems.add(new ServiceItem(R.drawable.kriya3, "kriya"));
        allItems.add(new ServiceItem(R.drawable.perkebunan4, "perkebunan"));
        allItems.add(new ServiceItem(R.drawable.kriya4, "kriya"));
        allItems.add(new ServiceItem(R.drawable.makanan2, "makanan"));
        allItems.add(new ServiceItem(R.drawable.pendidikan1, "pendidikan"));
        allItems.add(new ServiceItem(R.drawable.perkebunan1, "perkebunan"));
        allItems.add(new ServiceItem(R.drawable.kriya1, "kriya"));
        allItems.add(new ServiceItem(R.drawable.servis1, "servis"));
        allItems.add(new ServiceItem(R.drawable.kebersihan2, "kebersihan"));
        allItems.add(new ServiceItem(R.drawable.servis2, "servis"));
        allItems.add(new ServiceItem(R.drawable.kebersihan1, "kebersihan"));

        // 🧩 Initially show all
        populateGrid(allItems);

        // 🧩 Set filter click logic
        View.OnClickListener filterClickListener = v -> {
            // Reset previous filter background
            if (selectedFilter != null) resetFilterBackground(selectedFilter);

            // Highlight new filter
            selectedFilter = (FrameLayout) v;
            changeToSelectedBackground(selectedFilter);

            // Determine category
            String filter = "all";
            if (v.getId() == R.id.servisTag) filter = "servis";
            else if (v.getId() == R.id.kriyaTag) filter = "kriya";
            else if (v.getId() == R.id.makananTag) filter = "makanan";
            else if (v.getId() == R.id.kebersihanTag) filter = "kebersihan";
            else if (v.getId() == R.id.perkebunanTag) filter = "perkebunan";
            else if (v.getId() == R.id.pendidikanTag) filter = "pendidikan";
            else if (v.getId() == R.id.semuaTag) filter = "all";

            // Filter grid items
            filterGridByCategory(filter);
        };

        // Attach listeners
        semuaTag.setOnClickListener(filterClickListener);
        servisTag.setOnClickListener(filterClickListener);
        kriyaTag.setOnClickListener(filterClickListener);
        makananTag.setOnClickListener(filterClickListener);
        kebersihanTag.setOnClickListener(filterClickListener);
        perkebunanTag.setOnClickListener(filterClickListener);
        pendidikanTag.setOnClickListener(filterClickListener);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void populateGrid(List<ServiceItem> items) {
        jasaGrid.removeAllViews();

        for (int i = 0; i < items.size(); i++) {
            ServiceItem item = items.get(i);

            ImageView img = new ImageView(this);
            GridLayout.LayoutParams params = new GridLayout.LayoutParams();

            params.width = 0;
            params.height = 400;
            params.columnSpec = GridLayout.spec(i % 2, 1f);
            params.rowSpec = GridLayout.spec(i / 2);
            params.setMargins(8, 8, 8, 8);

            img.setLayoutParams(params);
            img.setScaleType(ImageView.ScaleType.CENTER_CROP);
            img.setBackgroundResource(item.imageRes);
            img.setTag(item.category);

            jasaGrid.addView(img);
        }
    }

    // filter by category
    private void filterGridByCategory(String category) {
        if (category.equals("all")) {
            populateGrid(allItems);
            return;
        }

        List<ServiceItem> filteredList = new ArrayList<>();
        for (ServiceItem item : allItems) {
            if (item.category.equals(category)) {
                filteredList.add(item);
            }
        }

        populateGrid(filteredList);
    }

    // reset background when deselected
    private void resetFilterBackground(FrameLayout layout) {
        if (layout.getId() == R.id.semuaTag)
            layout.setBackgroundResource(R.drawable.semua_tag);
        else if (layout.getId() == R.id.servisTag)
            layout.setBackgroundResource(R.drawable.servis_tag);
        else if (layout.getId() == R.id.kriyaTag)
            layout.setBackgroundResource(R.drawable.kriya_tag);
        else if (layout.getId() == R.id.makananTag)
            layout.setBackgroundResource(R.drawable.makanan_tag);
        else if (layout.getId() == R.id.kebersihanTag)
            layout.setBackgroundResource(R.drawable.kebersihan_tag);
        else if (layout.getId() == R.id.perkebunanTag)
            layout.setBackgroundResource(R.drawable.perkebunan_tag);
        else if (layout.getId() == R.id.pendidikanTag)
            layout.setBackgroundResource(R.drawable.pendidikan_tag);
    }

    // change to selected version
    private void changeToSelectedBackground(FrameLayout layout) {
        if (layout.getId() == R.id.semuaTag)
            layout.setBackgroundResource(R.drawable.semua_tag_selected);
        else if (layout.getId() == R.id.servisTag)
            layout.setBackgroundResource(R.drawable.servis_tag_selected);
        else if (layout.getId() == R.id.kriyaTag)
            layout.setBackgroundResource(R.drawable.kriya_tag_selected);
        else if (layout.getId() == R.id.makananTag)
            layout.setBackgroundResource(R.drawable.makanan_tag_selected);
        else if (layout.getId() == R.id.kebersihanTag)
            layout.setBackgroundResource(R.drawable.kebersihan_tag_selected);
        else if (layout.getId() == R.id.perkebunanTag)
            layout.setBackgroundResource(R.drawable.perkebunan_tag_selected);
        else if (layout.getId() == R.id.pendidikanTag)
            layout.setBackgroundResource(R.drawable.pendidikan_tag_selected);
    }

    static class ServiceItem {
        int imageRes;
        String category;

        ServiceItem(int imageRes, String category) {
            this.imageRes = imageRes;
            this.category = category;
        }
    }
}