package com.example.productapi.repository;

import com.example.productapi.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigDecimal;
import java.util.List;

// JpaRepository provides built-in methods
// for communicating with our database.

public interface ProductRepository
        extends JpaRepository<Product, Long> {

    // Assignment 4: Search products by category
    // and maximum price.
    //
    // Spring Data JPA automatically generates
    // the database query from this method name.

    List<Product> findByCategoryIgnoreCaseAndPriceLessThanEqual(
            String category,
            BigDecimal maxPrice
    );
}