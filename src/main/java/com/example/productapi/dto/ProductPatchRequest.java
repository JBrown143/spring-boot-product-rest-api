package com.example.productapi.dto;

import java.math.BigDecimal;

// This Data Transfer Object represents
// the fields that a client may update
// using a PATCH request.
//
// Fields that are omitted or null
// will not be updated.

public class ProductPatchRequest {

    private String name;

    private String category;

    private BigDecimal price;

    // Integer allows us to distinguish
    // between an omitted value (null)
    // and an explicitly supplied zero.

    private Integer stockQuantity;


    // =========================================
    // GETTERS
    // =========================================

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public Integer getStockQuantity() {
        return stockQuantity;
    }


    // =========================================
    // SETTERS
    // =========================================

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setStockQuantity(Integer stockQuantity) {
        this.stockQuantity = stockQuantity;
    }
}