package com.example.productapi.controller;

// Import our customer order entity.
import com.example.productapi.entity.CustomerOrder;

// Import our order service.
import com.example.productapi.service.OrderService;

// Import Spring's HTTP response class.
import org.springframework.http.ResponseEntity;

// Import Spring REST annotations.
import org.springframework.web.bind.annotation.*;

// Optional handles orders that may not exist.
import java.util.Optional;


// Registers this class as a REST controller.
@RestController

// Establishes the base URL for customer requests.
@RequestMapping("/api/customers")
public class OrderController {

    // =========================================
    // INSTANCE VARIABLE
    // =========================================

    // Allows the controller to communicate
    // with our service layer.

    private final OrderService orderService;


    // =========================================
    // CONSTRUCTOR
    // =========================================

    // Spring supplies the OrderService object
    // through constructor dependency injection.

    public OrderController(OrderService orderService) {

        this.orderService = orderService;
    }


    // =========================================
    // RETRIEVE CUSTOMER ORDER
    // Assignment 4
    // =========================================

    // This endpoint accepts two path variables.
    //
    // customerId identifies the customer.
    // orderId identifies the requested order.
    //
    // Both IDs must match a database record.

    @GetMapping("/{customerId}/orders/{orderId}")
    public ResponseEntity<CustomerOrder> getCustomerOrder(

            @PathVariable("customerId") Long customerId,

            @PathVariable("orderId") Long orderId) {

        // Ask the service layer to find an order
        // belonging to the specified customer.

        Optional<CustomerOrder> order =
                orderService.getCustomerOrder(
                        customerId,
                        orderId
                );

        // If a matching order exists,
        // return HTTP 200 OK with the order.

        if (order.isPresent()) {

            return ResponseEntity.ok(order.get());
        }

        // If the order does not exist or belongs
        // to a different customer, return HTTP 404.

        return ResponseEntity.notFound().build();
    }
}