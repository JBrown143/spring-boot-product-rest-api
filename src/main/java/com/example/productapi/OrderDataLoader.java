package com.example.productapi;

// Import our customer order entity.
import com.example.productapi.entity.CustomerOrder;

// Import the repository used to save orders.
import com.example.productapi.repository.OrderRepository;

// Import Spring Boot's startup runner.
import org.springframework.boot.CommandLineRunner;

// Registers this class as a Spring component.
import org.springframework.stereotype.Component;

import java.math.BigDecimal;


@Component
public class OrderDataLoader implements CommandLineRunner {

    // =========================================
    // INSTANCE VARIABLE
    // =========================================

    // Allows us to save customer orders
    // into our H2 database.

    private final OrderRepository orderRepository;


    // =========================================
    // CONSTRUCTOR
    // =========================================

    // Spring automatically injects the repository.

    public OrderDataLoader(OrderRepository orderRepository) {

        this.orderRepository = orderRepository;
    }


    // =========================================
    // POPULATE DATABASE AT STARTUP
    // Assignment 4
    // =========================================

    // Spring Boot automatically executes
    // this method during application startup.

    @Override
    public void run(String... args) {

        // Only insert sample orders if the
        // customer order table is empty.

        if (orderRepository.count() == 0) {

            orderRepository.save(
                    new CustomerOrder(
                            101L,
                            1L,
                            "Laptop purchase",
                            new BigDecimal("799.99")
                    )
            );

            orderRepository.save(
                    new CustomerOrder(
                            102L,
                            1L,
                            "Headphones purchase",
                            new BigDecimal("89.99")
                    )
            );

            orderRepository.save(
                    new CustomerOrder(
                            103L,
                            2L,
                            "Monitor purchase",
                            new BigDecimal("249.99")
                    )
            );

            orderRepository.save(
                    new CustomerOrder(
                            104L,
                            3L,
                            "Office chair purchase",
                            new BigDecimal("199.99")
                    )
            );

            System.out.println(
                    "Sample customer orders loaded successfully!"
            );
        }
    }
}