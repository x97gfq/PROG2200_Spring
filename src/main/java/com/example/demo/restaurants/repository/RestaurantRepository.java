package com.example.demo.restaurants.repository;

import com.example.demo.restaurants.model.Restaurant;
import org.springframework.data.mongodb.repository.MongoRepository;

/**
 * Spring Data MongoDB repository.
 * Provides CRUD methods (findAll, findById, save, deleteById, etc.) out of the box.
 */
public interface RestaurantRepository extends MongoRepository<Restaurant, String> {
    // You can add custom finder methods here if needed, e.g.:
    // List<Restaurant> findByCuisine(String cuisine);
}