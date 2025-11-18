package com.example.temuskill;

import android.widget.ImageButton;

public class RoleItem {
    String title, desc;
    int imageRes;
    int buttonImageRes, btnSlide;

    public RoleItem(String title, String desc, int imageRes, int buttonImageRes, int btnSlide) {
        this.title = title;
        this.desc = desc;
        this.imageRes = imageRes;
        this.buttonImageRes = buttonImageRes;
        this.btnSlide = btnSlide;
    }
}
