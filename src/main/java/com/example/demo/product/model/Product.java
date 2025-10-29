package com.example.demo.product.model;

import java.math.BigDecimal;

// This class represents a product with basic attributes
public class Product {
    private String id;         // Unique identifier
    private String name;       // Name of the product
    private int quantity;      // Quantity in stock
    private BigDecimal price;  // Price of the product
    // Constructors
    public Product() {}

    public Product(String id, String name, int quantity, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }
}