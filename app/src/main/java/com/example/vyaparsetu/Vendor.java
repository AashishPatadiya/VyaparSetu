package com.example.vyaparsetu;

import java.io.Serializable;

public class Vendor implements Serializable {
    private String id;
    private String name;
    private String category;
    private String location;
    private float rating;
    private String phone;
    private String email;
    private String description;

    public Vendor() {
        // Default constructor for Firebase / Serialization
    }

    public Vendor(String id, String name, String category, String location, float rating, String phone, String email, String description) {
        this.id = id;
        this.name = name;
        this.category = category;
        this.location = location;
        this.rating = rating;
        this.phone = phone;
        this.email = email;
        this.description = description;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public float getRating() { return rating; }
    public void setRating(float rating) { this.rating = rating; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
}
