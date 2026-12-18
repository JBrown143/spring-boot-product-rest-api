package com.example.productapi.service;

// Import our Product entity.
import com.example.productapi.entity.Product;

// Import the repository that communicates
// with our database.
import com.example.productapi.repository.ProductRepository;

// Spring annotations.
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.example.productapi.dto.ProductPatchRequest;
// Standard Java collection classes.
import java.util.List;
import java.util.Optional;
import java.math.BigDecimal;
// Registers this class as a Spring-managed
// service component.
//
// The service layer is responsible for
// application logic and database operations.

@Service
public class ProductService {

    // ==========================================
    // INSTANCE VARIABLES
    // ==========================================

    // The repository allows this service
    // to communicate with the database.
    private final ProductRepository productRepository;

    // ==========================================
    // CONSTRUCTOR DEPENDENCY INJECTION
    // ==========================================

    // Spring automatically supplies an instance
    // of ProductRepository through this constructor.

    public ProductService(
            ProductRepository productRepository) {

        this.productRepository = productRepository;
    }

    // ==========================================
    // GET ALL PRODUCTS
    // ==========================================

    // Retrieves every product from the database.
    //
    // This method will support:
    // GET /api/products

    public List<Product> getAllProducts() {

        return productRepository.findAll();
    }

    // ==========================================
    // GET PRODUCT BY ID
    // ==========================================

    // Searches the database for a specific ID.
    //
    // Optional allows us to represent a product
    // that may or may not exist.
    //
    // This method will support:
    // GET /api/products/{id}

    public Optional<Product> getProductById(Long id) {

        return productRepository.findById(id);
    }

    // ==========================================
    // CREATE A NEW PRODUCT
    // ==========================================

    // Receives product information from
    // the controller.
    //
    // Creates a new Product without an ID,
    // allowing the database to generate one.
    //
    // This prevents a supplied JSON ID from
    // accidentally updating an existing product.
    //
    // This method will support:
    // POST /api/products

    public Product createProduct(Product product) {

        Product newProduct = new Product(
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.getStockQuantity()
        );

        return productRepository.save(newProduct);
    }

    // ==========================================
    // UPDATE AN EXISTING PRODUCT
    // ==========================================

    // Searches for the existing product.
    //
    // If found, updates its instance variables
    // using information supplied by the client.
    //
    // If not found, returns an empty Optional.
    //
    // Transactional keeps the retrieval and
    // update operations within one transaction.
    //
    // This method will support:
    // PUT /api/products/{id}

    @Transactional
    public Optional<Product> updateProduct(
            Long id, Product updatedProduct) {

        Optional<Product> existingProduct =
                productRepository.findById(id);

        // Check whether the requested product exists.
        if (existingProduct.isEmpty()) {

            return Optional.empty();
        }

        // Retrieve the existing Product object
        // from its Optional container.
        Product product = existingProduct.get();

        // Update the existing object's fields.
        product.setName(updatedProduct.getName());

        product.setCategory(updatedProduct.getCategory());

        product.setPrice(updatedProduct.getPrice());

        product.setStockQuantity(
                updatedProduct.getStockQuantity()
        );

        // Save the updated product.
        Product savedProduct =
                productRepository.save(product);

        // Return the updated product inside
        // an Optional container.
        return Optional.of(savedProduct);
    }

    // ==========================================
    // DELETE A PRODUCT
    // ==========================================

    // Searches for the requested product.
    //
    // If the product exists, delete it
    // and return true.
    //
    // If the product does not exist,
    // return false.
    //
    // Transactional keeps the lookup and
    // deletion within one transaction.
    //
    // This method will support:
    // DELETE /api/products/{id}

    @Transactional
    public boolean deleteProduct(Long id) {

        Optional<Product> product =
                productRepository.findById(id);

        // Product does not exist.
        if (product.isEmpty()) {

            return false;
        }

        // Delete the existing product.
        productRepository.delete(product.get());

        return true;
    }
    // =========================================
// GET PRODUCT CATEGORY BY ID
// Assignment 4
// =========================================

// Retrieves only the category of a product
// rather than returning the entire product.
//
// Optional allows us to handle situations
// where the requested product does not exist.

    public Optional<String> getProductCategory(Long id) {

        // Search the database for a product
        // matching the supplied ID.

        Optional<Product> product =
                productRepository.findById(id);

        // If the product exists, extract its category.
        // Otherwise, return an empty Optional.

        return product.map(Product::getCategory);
    }
    // =========================================
// SEARCH PRODUCTS
// Assignment 4
// =========================================

// Accepts a product category and maximum price.
//
// Passes both parameters to the repository,
// which searches our H2 database and returns
// a list of matching products.

    public List<Product> searchProducts(
            String category,
            BigDecimal maxPrice) {

        return productRepository
                .findByCategoryIgnoreCaseAndPriceLessThanEqual(
                        category,
                        maxPrice
                );
    }
    // =========================================
// PARTIALLY UPDATE A PRODUCT
// Assignment 4
// =========================================

// Updates only the fields that the
// client supplied in the PATCH request.

    @Transactional
    public Optional<Product> patchProduct(
            Long id,
            ProductPatchRequest request) {

        // Search for the existing product.

        Optional<Product> product =
                productRepository.findById(id);

        // Return an empty Optional if the
        // requested product does not exist.

        if (product.isEmpty()) {
            return Optional.empty();
        }

        // Retrieve the existing Product object.

        Product existingProduct = product.get();

        // Update the name only if supplied.

        if (request.getName() != null) {
            existingProduct.setName(request.getName());
        }

        // Update the category only if supplied.

        if (request.getCategory() != null) {
            existingProduct.setCategory(
                    request.getCategory()
            );
        }

        // Update the price only if supplied.

        if (request.getPrice() != null) {
            existingProduct.setPrice(request.getPrice());
        }

        // Update the stock quantity only if supplied.

        if (request.getStockQuantity() != null) {
            existingProduct.setStockQuantity(
                    request.getStockQuantity()
            );
        }

        // Save the updated product to the database.

        Product savedProduct =
                productRepository.save(existingProduct);

        // Return the updated product.

        return Optional.of(savedProduct);
    }
}
