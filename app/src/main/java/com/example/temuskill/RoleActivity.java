package com.example.temuskill;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class RoleActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role);

        ViewPager2 rolePager = findViewById(R.id.rolePager);
        rolePager.setUserInputEnabled(false);

        // Create your card data
        List<RoleItem> roleList = new ArrayList<>();
        roleList.add(new RoleItem("Pencari Jasa","Temukan penyedia jasa terpercaya di sekitarmu. Mulai dari servis AC, menjahit, hingga membuat kue – semua ada!", R.drawable.role1, R.drawable.pencari_button, R.drawable.next_role));
        roleList.add(new RoleItem("Penyedia Jasa","Tawarkan keahlianmu dan dapatkan pelanggan baru dengan mudah. Jadilah bagian dari komunitas TemuSkill.", R.drawable.role2, R.drawable.penyedia_button, R.drawable.prev_role));

        // ✅ Use RoleAdapter (not CardAdapter)
        RoleAdapter adapter = new RoleAdapter(roleList, rolePager, this);
        rolePager.setAdapter(adapter);
    }
}