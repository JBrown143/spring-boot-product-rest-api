package com.example.productapi.entity;

// Import the JPA annotations used to map
// Java objects to relational database tables.
import jakarta.persistence.*;

// BigDecimal is preferred over double for
// monetary values because it provides precise
// decimal arithmetic.
import java.math.BigDecimal;

// Identifies this class as a JPA entity.
@Entity

// Specifies the name of our database table.
@Table(name = "products")
public class Product {

    // ==========================================
    // INSTANCE VARIABLES
    // ==========================================

    // Identifies the primary key of the table.
    @Id

    // Allows the database to automatically
    // generate a unique ID for each new product.
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // The name of the product.
    @Column(nullable = false)
    private String name;

    // The category to which the product belongs.
    @Column(nullable = false)
    private String category;

    // The price of the product.
    //
    // Precision = total number of digits.
    // Scale = number of digits after the decimal.
    //
    // Example: 899.99
    @Column(nullable = false, precision = 10, scale = 2)
    private BigDecimal price;

    // The number of units currently in stock.
    @Column(nullable = false)
    private int stockQuantity;

    // ==========================================
    // NO-ARGUMENT CONSTRUCTOR
    // ==========================================

    // Required by JPA so Hibernate can create
    // Product objects when retrieving records.
    //
    // Also useful when converting incoming
    // JSON request bodies into Java objects.
    public Product() {
    }

    // ==========================================
    // PARAMETERIZED CONSTRUCTOR
    // ==========================================

    // Allows us to create and initialize
    // a Product object in one statement.
    //
    // We do not include id because the
    // database generates it automatically.
    public Product(String name,
                   String category,
                   BigDecimal price,
                   int stockQuantity) {

        this.name = name;
        this.category = category;
        this.price = price;
        this.stockQuantity = stockQuantity;
    }

    // ==========================================
    // GETTERS
    // ==========================================

    // Getters allow other classes to access
    // our private instance variables.
    //
    // Jackson can also use these getters
    // when converting Product objects to JSON.

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public int getStockQuantity() {
        return stockQuantity;
    }

    // ==========================================
    // SETTERS
    // ==========================================

    // Setters allow existing products to
    // be modified.
    //
    // Our ProductService will use these
    // methods when processing PUT requests.
    //
    // Jackson can also use them when converting
    // incoming JSON into Product objects.

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public void setStockQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    // ==========================================
    // TOSTRING METHOD
    // ==========================================

    // Provides a readable representation of
    // a Product object for debugging and logging.

    @Override
    public String toString() {

        return "Product{id=" + id
                + ", name='" + name + '\''
                + ", category='" + category + '\''
                + ", price=$" + price
                + ", stockQuantity=" + stockQuantity
                + '}';
    }
}