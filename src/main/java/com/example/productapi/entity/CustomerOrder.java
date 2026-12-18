package com.example.productapi.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

import java.math.BigDecimal;

// Registers this class as a JPA database entity.
@Entity
@Table(name = "customer_orders")
public class CustomerOrder {

    // =========================================
    // INSTANCE VARIABLES
    // =========================================

    // Primary key identifying each order.
    @Id
    private Long id;

    // Identifies the customer who owns the order.
    @Column(nullable = false)
    private Long customerId;

    // Describes the customer's purchase.
    @Column(nullable = false)
    private String description;

    // Stores the monetary total of the order.
    @Column(nullable = false)
    private BigDecimal total;


    // =========================================
    // NO-ARGUMENT CONSTRUCTOR
    // =========================================

    // Required by JPA and Hibernate.
    public CustomerOrder() {
    }


    // =========================================
    // PARAMETERIZED CONSTRUCTOR
    // =========================================

    // Allows us to create an order by supplying
    // all four values at the same time.
    //
    // OrderDataLoader uses this constructor.

    public CustomerOrder(
            Long id,
            Long customerId,
            String description,
            BigDecimal total) {

        this.id = id;
        this.customerId = customerId;
        this.description = description;
        this.total = total;
    }


    // =========================================
    // GETTERS
    // =========================================

    public Long getId() {
        return id;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public String getDescription() {
        return description;
    }

    public BigDecimal getTotal() {
        return total;
    }


    // =========================================
    // SETTERS
    // =========================================

    public void setId(Long id) {
        this.id = id;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }
}