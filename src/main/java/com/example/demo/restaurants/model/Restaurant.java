package com.example.demo.restaurants.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import jakarta.validation.constraints.NotBlank;

/**
 * The Restaurant document maps to the "restaurants" collection in MongoDB.
 * Fields here become the JSON structure stored in MongoDB.
 */
@Document(collection = "restaurants")
public class Restaurant {

    // MongoDB's primary key; Spring will store this as the _id field in Mongo
    @Id
    private String id;

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "cuisine is required")
    private String cuisine;

    @NotBlank(message = "borough is required")
    private String borough;

    // --- Constructors (needed by Spring / Jackson) ---
    public Restaurant() {}

    public Restaurant(String id, String name, String cuisine, String borough) {
        this.id = id;
        this.name = name;
        this.cuisine = cuisine;
        this.borough = borough;
    }

    // --- Getters and Setters ---
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCuisine() { return cuisine; }
    public void setCuisine(String cuisine) { this.cuisine = cuisine; }

    public String getBorough() { return borough; }
    public void setBorough(String borough) { this.borough = borough; }
}