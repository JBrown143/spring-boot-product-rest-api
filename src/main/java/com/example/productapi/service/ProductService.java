package com.example.productapi.service;

// Import our Product entity.
import com.example.productapi.entity.Product;

// Import the repository that communicates
// with our database.
import com.example.productapi.repository.ProductRepository;

// Spring annotations.
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

// Standard Java collection classes.
import java.util.List;
import java.util.Optional;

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
}