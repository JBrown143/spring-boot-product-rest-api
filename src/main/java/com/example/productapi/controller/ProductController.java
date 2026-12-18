package com.example.productapi.controller;

import com.example.productapi.entity.Product;
import com.example.productapi.service.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.math.BigDecimal;
import com.example.productapi.dto.ProductPatchRequest;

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
    // =========================================
// GET PRODUCT CATEGORY BY ID
// Assignment 4
// =========================================

// Handles GET /api/products/{id}/category.
// Returns only the category of a product.

    @GetMapping("/{id}/category")
    public ResponseEntity<String> getProductCategory(
            @PathVariable("id") Long id) {

        // Pass the product ID to the service layer.
        Optional<String> category =
                productService.getProductCategory(id);

        // If the product exists, return its category
        // with an HTTP 200 OK response.
        if (category.isPresent()) {
            return ResponseEntity.ok(category.get());
        }

        // If the product does not exist,
        // return HTTP 404 Not Found.
        return ResponseEntity.notFound().build();
    }
    // =========================================
// SEARCH PRODUCTS USING QUERY PARAMETERS
// Assignment 4
// =========================================

// The category parameter is required.
// The maxPrice parameter is optional.
// Its default value is 10000.

    @GetMapping("/search")
    public ResponseEntity<?> searchProducts(

            @RequestParam(name = "category")
            String category,

            @RequestParam(
                    name = "maxPrice",
                    required = false,
                    defaultValue = "10000"
            )
            BigDecimal maxPrice) {

        // Reject negative prices with HTTP 400.
        if (maxPrice.compareTo(BigDecimal.ZERO) < 0) {
            return ResponseEntity.badRequest()
                    .body("maxPrice cannot be negative.");
        }

        // Reject blank categories with HTTP 400.
        if (category.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Category cannot be blank.");
        }

        // Ask the service layer to retrieve
        // matching products from the database.
        List<Product> products =
                productService.searchProducts(
                        category,
                        maxPrice
                );

        // Return the matching products with HTTP 200.
        return ResponseEntity.ok(products);
    }
    // =========================================
// COMBINE PATH VARIABLE AND QUERY PARAMETER
// Assignment 4
// =========================================

// Checks whether a particular product
// belongs to a specified category.
//
// The product ID comes from the URL path.
// The category comes from a query parameter.

    @GetMapping("/{id}/category/matches")
    public ResponseEntity<?> checkProductCategory(

            @PathVariable("id") Long id,

            @RequestParam(name = "category")
            String category) {

        // Reject blank categories.
        if (category.isBlank()) {
            return ResponseEntity.badRequest()
                    .body("Category cannot be blank.");
        }

        // Retrieve the product's actual category
        // using our existing service method.

        Optional<String> actualCategory =
                productService.getProductCategory(id);

        // Return HTTP 404 if the product
        // does not exist.

        if (actualCategory.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        // Compare the actual category with
        // the category supplied by the user.
        //
        // equalsIgnoreCase ignores differences
        // between uppercase and lowercase letters.

        boolean matches = actualCategory.get()
                .equalsIgnoreCase(category);

        // Return HTTP 200 with true or false.

        return ResponseEntity.ok(matches);
    }
    // =========================================
// PATCH PRODUCT
// Assignment 4
// =========================================

// Accepts a product ID through a path variable
// and partial product data through a JSON body.

    @PatchMapping("/{id}")
    public ResponseEntity<?> patchProduct(

            @PathVariable("id") Long id,

            @RequestBody ProductPatchRequest request) {

        // Reject negative prices.

        if (request.getPrice() != null &&
                request.getPrice()
                        .compareTo(BigDecimal.ZERO) < 0) {

            return ResponseEntity.badRequest()
                    .body("Price cannot be negative.");
        }

        // Reject negative stock quantities.

        if (request.getStockQuantity() != null &&
                request.getStockQuantity() < 0) {

            return ResponseEntity.badRequest()
                    .body("Stock quantity cannot be negative.");
        }

        // Reject blank product names.

        if (request.getName() != null &&
                request.getName().isBlank()) {

            return ResponseEntity.badRequest()
                    .body("Name cannot be blank.");
        }

        // Reject blank categories.

        if (request.getCategory() != null &&
                request.getCategory().isBlank()) {

            return ResponseEntity.badRequest()
                    .body("Category cannot be blank.");
        }

        // Pass the valid request to the service.

        Optional<Product> product =
                productService.patchProduct(id, request);

        // Return HTTP 200 with the updated product.

        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());
        }

        // Return HTTP 404 if the product
        // does not exist.

        return ResponseEntity.notFound().build();
    }
}