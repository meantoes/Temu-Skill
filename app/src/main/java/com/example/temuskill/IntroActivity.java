package com.example.temuskill;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import java.util.ArrayList;
import java.util.List;

public class IntroActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_intro);

        ViewPager2 viewPager = findViewById(R.id.viewPager);
        viewPager.setUserInputEnabled(false);

        // Create card list with unique buttons
        List<CardItem> cardList = new ArrayList<>();
        cardList.add(new CardItem("Selamat Datang di TemuSkill!", "Temukan dan tawarkan keahlianmu. Akses mudah untuk semua jenis jasa, dari tangan-tangan ahli di sekitarmu.", R.drawable.intro1, "Lewati", R.drawable.next_button));
        cardList.add(new CardItem("Butuh jasa cepat dan terpercaya?", "Cari penyedia jasa terdekat sesuai kebutuhanmu – semua diverifikasi dan punya portofolio nyata.", R.drawable.intro2, "Kembali", R.drawable.next_button));
        cardList.add(new CardItem("Ubah keahlian jadi penghasilan!", "Daftarkan skill kamu, buat profil, dan mulai dapat pelanggan baru – dari lingkungan sekitar hingga seluruh Indonesia.", R.drawable.intro3, "Kembali", R.drawable.next_button));
        cardList.add(new CardItem("Siapapun bisa bergabung", "Aplikasi ini dirancang ramah disabilitas. Semua orang punya tempat untuk tumbuh dan dihargai di TemuSkill.", R.drawable.intro4, "Kembali", R.drawable.mulai_button));

        // Set adapter
        CardAdapter adapter = new CardAdapter(cardList, viewPager, this);
        viewPager.setAdapter(adapter);

    }
}