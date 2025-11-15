package com.example.fragmentandviewpager;

public class OnePieceItem {
    private String title;
    private String subtitle;
    private String iconLetter;
    private int backgroundColor;

    public OnePieceItem(String title, String subtitle, String iconLetter, int backgroundColor) {
        this.title = title;
        this.subtitle = subtitle;
        this.iconLetter = iconLetter;
        this.backgroundColor = backgroundColor;
    }

    public String getTitle() { return title; }
    public String getSubtitle() { return subtitle; }
    public String getIconLetter() { return iconLetter; }
    public int getBackgroundColor() { return backgroundColor; }
}