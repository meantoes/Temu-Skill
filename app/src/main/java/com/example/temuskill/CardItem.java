package com.example.temuskill;

public class CardItem {
    String title;
    String desc;
    int imageRes;
    String buttonText;
    int buttonImageRes;

    // Constructor (you can choose to use either text or image for button)
    public CardItem(String title, String desc, int imageRes, String buttonText, int buttonImageRes) {
        this.title = title;
        this.desc = desc;
        this.imageRes = imageRes;
        this.buttonText = buttonText;
        this.buttonImageRes = buttonImageRes;
    }
}