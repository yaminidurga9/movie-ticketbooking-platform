package com.example.demo;

public class Movie {
    private String name;
    private String time;
    private String imageUrl;

    // ✅ Default constructor (important for Spring)
    public Movie() {
    }

    // ✅ Constructor with all fields
    public Movie(String name, String time, String imageUrl) {
        this.name = name;
        this.time = time;
        this.imageUrl = imageUrl;
    }

    // ✅ Getters and Setters
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getTime() {
        return time;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
