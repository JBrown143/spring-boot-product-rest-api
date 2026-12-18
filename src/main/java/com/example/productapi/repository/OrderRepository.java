package com.example.productapi.repository;

import com.example.productapi.entity.CustomerOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

// JpaRepository provides built-in database operations
// for our CustomerOrder entity.
//
// Long represents the data type of our primary key.

public interface OrderRepository
        extends JpaRepository<CustomerOrder, Long> {

    // =========================================
    // FIND ORDER BELONGING TO A CUSTOMER
    // Assignment 4
    // =========================================

    // Searches for an order that matches BOTH
    // the order ID and the customer ID.
    //
    // If either value does not match,
    // an empty Optional is returned.
    //
    // Spring Data JPA automatically generates
    // the database query from the method name.

    Optional<CustomerOrder> findByIdAndCustomerId(
            Long id,
            Long customerId
    );
}