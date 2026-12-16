package com.example.productapi.controller;

import com.example.productapi.entity.Product;
import com.example.productapi.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;

// Registers this class as a REST controller.
// Java objects returned by this controller
// are automatically converted into JSON.
@RestController
@RequestMapping("/api/products")
public class ProductController {

    // The controller delegates business logic
    // to the service layer.
    private final ProductService productService;

    // Constructor dependency injection.
    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    // GET ALL PRODUCTS
    // GET /api/products
    // Returns 200 OK.

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {

        List<Product> products =
                productService.getAllProducts();

        return ResponseEntity.ok(products);
    }

    // GET PRODUCT BY ID
    // GET /api/products/{id}
    // Returns 200 OK or 404 Not Found.

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(
            @PathVariable("id") Long id) {

        Optional<Product> product =
                productService.getProductById(id);

        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        }

        return ResponseEntity.notFound().build();
    }

    // CREATE PRODUCT
    // POST /api/products
    // Returns 201 Created.

    @PostMapping
    public ResponseEntity<Product> createProduct(
            @RequestBody Product product) {

        Product savedProduct =
                productService.createProduct(product);

        URI location = URI.create(
                "/api/products/" + savedProduct.getId()
        );

        return ResponseEntity
                .created(location)
                .body(savedProduct);
    }

    // UPDATE PRODUCT
    // PUT /api/products/{id}
    // Returns 200 OK or 404 Not Found.

    @PutMapping("/{id}")
    public ResponseEntity<Product> updateProduct(
            @PathVariable("id") Long id,
            @RequestBody Product updatedProduct) {

        Optional<Product> product =
                productService.updateProduct(id, updatedProduct);

        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        }

        return ResponseEntity.notFound().build();
    }

    // DELETE PRODUCT
    // DELETE /api/products/{id}
    // Returns 204 No Content or 404 Not Found.

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(
            @PathVariable("id") Long id) {

        boolean deleted =
                productService.deleteProduct(id);

        if (deleted) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.notFound().build();
    }
}