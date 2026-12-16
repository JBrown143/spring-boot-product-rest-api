# Spring Boot Product Inventory REST API

## Project Overview

A RESTful product inventory management API developed using
Java 21, Spring Boot, Spring Data JPA, Hibernate, and an
in-memory H2 relational database.

The application exposes HTTP endpoints that allow clients
to create, retrieve, update, and delete product records.

This project demonstrates REST API development, HTTP request
mapping, JSON serialization and deserialization, dependency
injection, transaction management, layered application
architecture, and relational database integration.

## Technologies Used

- Java 21
- Spring Boot 4.2.0
- Spring MVC
- Spring Data JPA
- Hibernate
- H2 Database
- Jackson
- Apache Tomcat
- Maven
- IntelliJ IDEA
- curl
- Git and GitHub

## Application Features

- Retrieve all products.
- Retrieve an individual product by ID.
- Create products using JSON request bodies.
- Update existing product records.
- Delete product records.
- Return appropriate HTTP response status codes.
- Handle requests for nonexistent products.
- Automatically generate product IDs.
- Persist product information during application execution.
- Separate HTTP handling from business logic and data access.

## Application Architecture

The application follows a layered architecture that separates
HTTP request handling, business logic, and database operations.

```text
Client (Browser / curl / Postman)
              |
              v
      ProductController
              |
              v
       ProductService
              |
              v
     ProductRepository
              |
              v
         Hibernate
              |
              v
         H2 Database
```

### Controller Layer

ProductController.java receives incoming HTTP requests
and maps them to the appropriate controller methods.

It uses ResponseEntity to return HTTP status codes,
response headers, and JSON response bodies.

The controller delegates application logic to the service
layer instead of communicating directly with the repository.

### Service Layer

ProductService.java contains the application logic for
creating, retrieving, updating, and deleting products.

The service checks whether requested products exist
before performing update and delete operations.

Transactional methods are used to keep related database
operations within a single transaction.

### Repository Layer

ProductRepository.java extends JpaRepository<Product, Long>.

Spring Data JPA automatically provides implementations
for standard database operations, including:

- findAll()
- findById()
- save()
- delete()
- existsById()
- count()

### Entity Layer

Product.java represents a JPA entity mapped to the
products table in the H2 relational database.

The entity defines the structure of each product record.

## Project Structure

```text
src/main/
    java/com/example/productapi/
        controller/
            ProductController.java
        entity/
            Product.java
        repository/
            ProductRepository.java
        service/
            ProductService.java
        ProductapiApplication.java
    resources/
        application.properties

src/test/
    java/com/example/productapi/
        ProductapiApplicationTests.java

evidence/
    api-test-results.txt

README.md
pom.xml
```

## Product Entity

| Field | Java Type | Description |
|---|---|---|
| id | Long | Automatically generated primary key |
| name | String | Product name |
| category | String | Product category |
| price | BigDecimal | Product price |
| stockQuantity | int | Available inventory quantity |

BigDecimal is used for monetary values to avoid
floating-point precision issues.

JPA annotations configure the mapping between Java
objects and relational database records.

## REST API Endpoints

Base URL:

```text
http://localhost:8080/api/products
```

| HTTP Method | Endpoint | Description | Success Status |
|---|---|---|---|
| GET | /api/products | Retrieve all products | 200 OK |
| GET | /api/products/{id} | Retrieve a product by ID | 200 OK |
| POST | /api/products | Create a new product | 201 Created |
| PUT | /api/products/{id} | Update an existing product | 200 OK |
| DELETE | /api/products/{id} | Delete an existing product | 204 No Content |

## HTTP Status Codes

| Status Code | Description |
|---|---|
| 200 OK | Request completed successfully |
| 201 Created | New product created successfully |
| 204 No Content | Product deleted successfully |
| 400 Bad Request | Invalid or missing request body, for example |
| 404 Not Found | Requested product does not exist |

The GET, PUT, and DELETE endpoints return 404 Not Found
when the requested product ID does not exist.

## Spring REST Annotations

| Annotation | Purpose |
|---|---|
| @RestController | Registers a REST controller |
| @RequestMapping | Defines a base endpoint URL |
| @GetMapping | Maps HTTP GET requests |
| @PostMapping | Maps HTTP POST requests |
| @PutMapping | Maps HTTP PUT requests |
| @DeleteMapping | Maps HTTP DELETE requests |
| @PathVariable | Extracts values from the request URL |
| @RequestBody | Converts incoming JSON into a Java object |
| @Service | Registers a service component |
| @Transactional | Defines a database transaction boundary |

## Running the Application

### Prerequisites

- Java Development Kit 21
- Internet access for downloading Maven dependencies
- A terminal or IntelliJ IDEA

Clone the repository and open the project directory.

Compile the project using the Maven Wrapper:

```powershell
.\mvnw.cmd clean compile
```

Start the Spring Boot application:

```powershell
.\mvnw.cmd spring-boot:run
```

The embedded Tomcat server starts on port 8080.

Keep the server running while executing API requests
from a separate terminal.

## Example API Requests

The following examples use curl.exe in Windows PowerShell.

These examples assume a newly started application with
an empty database. If a different product ID is generated,
replace 1 with the ID returned by the POST request.

### 1. Retrieve All Products

```powershell
curl.exe -i http://localhost:8080/api/products
```

Expected status: 200 OK.

### 2. Create a Product

```powershell
$json = '{"name":"Laptop","category":"Electronics","price":899.99,"stockQuantity":12}'

$json | curl.exe -i -X POST "http://localhost:8080/api/products" -H "Content-Type: application/json" --data-binary '@-'
```

Expected status: 201 Created.

Example response:

```json
{
    "id": 1,
    "name": "Laptop",
    "category": "Electronics",
    "price": 899.99,
    "stockQuantity": 12
}
```

The response also includes a Location header identifying
the URL of the newly created product.

### 3. Retrieve Product by ID

```powershell
curl.exe -i http://localhost:8080/api/products/1
```

Expected status: 200 OK.

### 4. Update an Existing Product

```powershell
$json = '{"name":"Laptop","category":"Electronics","price":799.99,"stockQuantity":20}'

$json | curl.exe -i -X PUT "http://localhost:8080/api/products/1" -H "Content-Type: application/json" --data-binary '@-'
```

Expected status: 200 OK.

Example response:

```json
{
    "id": 1,
    "name": "Laptop",
    "category": "Electronics",
    "price": 799.99,
    "stockQuantity": 20
}
```

### 5. Delete a Product

```powershell
curl.exe -i -X DELETE http://localhost:8080/api/products/1
```

Expected status: 204 No Content.

### 6. Retrieve a Nonexistent Product

After deleting product ID 1, execute:

```powershell
curl.exe -i http://localhost:8080/api/products/1
```

Expected status: 404 Not Found.

### 7. Update a Nonexistent Product

```powershell
$json = '{"name":"Laptop","category":"Electronics","price":699.99,"stockQuantity":25}'

$json | curl.exe -i -X PUT "http://localhost:8080/api/products/1" -H "Content-Type: application/json" --data-binary '@-'
```

Expected status: 404 Not Found.

### 8. Delete a Nonexistent Product

```powershell
curl.exe -i -X DELETE http://localhost:8080/api/products/1
```

Expected status: 404 Not Found.

### 9. Verify Product Removal

```powershell
curl.exe -i http://localhost:8080/api/products
```

Expected status: 200 OK.

Expected response:

```json
[]
```

## API Testing Results

All required REST endpoint behaviors were demonstrated
using curl commands and HTTP response status codes.

| Test | Expected Status | Result |
|---|---|---|
| Retrieve all products | 200 | Passed |
| Create product | 201 | Passed |
| Retrieve product by ID | 200 | Passed |
| Update product | 200 | Passed |
| Delete product | 204 | Passed |
| Retrieve nonexistent product | 404 | Passed |
| Update nonexistent product | 404 | Passed |
| Delete nonexistent product | 404 | Passed |
| Verify product removal | 200 | Passed |

The complete HTTP testing evidence is available here:

[API Test Results](evidence/api-test-results.txt)

The evidence also includes an initial unsuccessful POST
request returning 400 Bad Request, followed by a corrected
request returning 201 Created.

## Database Configuration

The application uses an in-memory H2 database.

```properties
spring.datasource.url=jdbc:h2:mem:productdb
spring.jpa.hibernate.ddl-auto=create-drop
```

Hibernate automatically creates the database table
when the application starts.

The database contents are temporary and are removed
when the application shuts down.

## Running Maven Tests

Stop the running application before executing:

```powershell
.\mvnw.cmd clean test
```

## Skills Demonstrated

- RESTful API development
- Java object-oriented programming
- Spring Boot application configuration
- Spring MVC controllers
- HTTP request and response handling
- JSON serialization and deserialization
- CRUD operations
- Spring Data JPA repositories
- Hibernate object-relational mapping
- Dependency injection
- Transaction management
- Layered application architecture
- API testing using curl
- Git version control
- Technical documentation

## Future Improvements

- Integrate PostgreSQL or MySQL.
- Add request validation.
- Introduce Data Transfer Objects (DTOs).
- Implement centralized exception handling.
- Add Spring Security and authentication.
- Implement pagination and product searching.
- Add automated REST API integration tests.
- Containerize the application using Docker.
- Configure CI/CD using GitHub Actions.
- Deploy the REST API to AWS.
- Integrate Amazon RDS and Amazon CloudWatch.