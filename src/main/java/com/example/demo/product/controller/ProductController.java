package com.example.demo.product.controller;

import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import com.example.demo.product.model.Product;

// This annotation marks the class as a REST controller
@RestController
@RequestMapping("/products") // Base URL for all product-related endpoints
public class ProductController {

    // This method handles GET requests to /products
    @GetMapping
    public List<Product> getProducts() {
        // Returns a hardcoded list of sample products
        return Arrays.asList(
            new Product("1", "Laptop", 10, new BigDecimal("999.99")),
            new Product("2", "Smartphone", 25, new BigDecimal("499.99")),
            new Product("3", "Headphones", 50, new BigDecimal("79.99"))
        );
    }
}