package com.example.productapi.service;

// Import our customer order entity.
import com.example.productapi.entity.CustomerOrder;

// Import the repository that communicates
// with our H2 database.
import com.example.productapi.repository.OrderRepository;

// Import Spring annotations.
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Optional handles situations where an
// order may or may not exist.
import java.util.Optional;


// Registers this class as a Spring-managed service.
@Service
public class OrderService {

    // =========================================
    // INSTANCE VARIABLE
    // =========================================

    // Allows our service to communicate
    // with the database through the repository.

    private final OrderRepository orderRepository;


    // =========================================
    // CONSTRUCTOR
    // =========================================

    // Spring automatically supplies the repository
    // when it creates an OrderService object.
    //
    // This is called dependency injection.

    public OrderService(OrderRepository orderRepository) {

        this.orderRepository = orderRepository;
    }


    // =========================================
    // RETRIEVE CUSTOMER ORDER
    // Assignment 4
    // =========================================

    // Retrieves an order only if the order ID
    // AND customer ID match.
    //
    // readOnly = true indicates that this
    // transaction is intended to retrieve data,
    // rather than modify it.

    @Transactional(readOnly = true)
    public Optional<CustomerOrder> getCustomerOrder(
            Long customerId,
            Long orderId) {

        // Pass both IDs to our repository.
        // If no matching order exists,
        // an empty Optional is returned.

        return orderRepository.findByIdAndCustomerId(
                orderId,
                customerId
        );
    }
}