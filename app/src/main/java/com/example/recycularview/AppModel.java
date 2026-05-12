package com.example.recycularview;

public class AppModel {
    private String title, category, rating, size;
    private int image;

    public AppModel(String title, String category, String rating, String size, int image) {
        this.title = title;
        this.category = category;
        this.rating = rating;
        this.size = size;
        this.image = image;
    }

    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public String getRating() { return rating; }
    public String getSize() { return size; }
    public int getImage() { return image; }
}