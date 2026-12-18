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

---

# Assignment 4: Handling Request Parameters and Path Variables

## Project Overview

This assignment extends the existing Product REST API
from Assignment 3 by introducing flexible product
searches, multiple path variables, optional query
parameters, partial updates, and input validation.

The application follows a layered architecture that
separates HTTP request handling, business logic,
and database operations.

## Technologies Used

- Java 21
- Spring Boot
- Spring REST
- Spring Data JPA
- Hibernate
- H2 In-Memory Database
- Maven
- IntelliJ IDEA
- Git and GitHub
- PowerShell and curl

## Application Architecture

Client
|
Controller Layer
|
Service Layer
|
Repository Layer
|
H2 Database

The controller handles incoming HTTP requests.
The service layer processes application logic.
The repository communicates with the database.
DTOs represent incoming partial update requests.

## Project Structure

```text
com.example.productapi
├── controller
│   ├── ProductController.java
│   └── OrderController.java
├── dto
│   └── ProductPatchRequest.java
├── entity
│   ├── Product.java
│   └── CustomerOrder.java
├── repository
│   ├── ProductRepository.java
│   └── OrderRepository.java
├── service
│   ├── ProductService.java
│   └── OrderService.java
├── OrderDataLoader.java
└── ProductapiApplication.java
```

## Running the Application

Compile the project:

```powershell
.\mvnw.cmd clean compile
```

Start the Spring Boot application:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs on:

http://localhost:8080

The H2 database is stored in memory.
Product records are lost when the application stops.
Sample customer orders are automatically loaded
during application startup.

## Existing CRUD Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/products | Retrieve all products |
| GET | /api/products/{id} | Retrieve one product |
| POST | /api/products | Create a product |
| PUT | /api/products/{id} | Update a product |
| DELETE | /api/products/{id} | Delete a product |

## Create a Sample Product

Before testing the product endpoints, create a product
using the following Windows PowerShell command:

```powershell
Invoke-RestMethod -Method Post -Uri "http://localhost:8080/api/products" -ContentType "application/json" -Body '{"name":"Laptop","category":"Electronics","price":799.99,"stockQuantity":10}'
```

The examples below assume that the returned product
ID is 1. Substitute the actual ID if necessary.

## Assignment 4 REST Endpoints

### 1. Retrieve Product Category

GET /api/products/{id}/category

Returns only the category of the requested product.

| Parameter | Location | Type | Required |
|---|---|---|---|
| id | Path | Long | Yes |

Example:

```powershell
curl.exe -i "http://localhost:8080/api/products/1/category"
```

Expected response:

HTTP 200 OK

```text
Electronics
```

A nonexistent product returns HTTP 404 Not Found.

### 2. Search Products

GET /api/products/search

Filters products by category and maximum price.
Category matching is case-insensitive.

| Parameter | Location | Type | Required | Default |
|---|---|---|---|---|
| category | Query | String | Yes | None |
| maxPrice | Query | BigDecimal | No | 10000 |

Example with both parameters:

```powershell
curl.exe -i "http://localhost:8080/api/products/search?category=Electronics&maxPrice=1000"
```

Example using the optional parameter's default value:

```powershell
curl.exe -i "http://localhost:8080/api/products/search?category=Electronics"
```

Validation failure example:

```powershell
curl.exe -i "http://localhost:8080/api/products/search?category=Electronics&maxPrice=-50"
```

Expected response:

HTTP 400 Bad Request

```text
maxPrice cannot be negative.
```

Missing or blank categories also return HTTP 400.
A successful search with no matching products
returns HTTP 200 with an empty JSON array.

### 3. Retrieve a Customer Order

GET /api/customers/{customerId}/orders/{orderId}

Retrieves an order only when both the customer ID
and order ID match a database record.

| Parameter | Location | Type | Required |
|---|---|---|---|
| customerId | Path | Long | Yes |
| orderId | Path | Long | Yes |

Valid request:

```powershell
curl.exe -i "http://localhost:8080/api/customers/1/orders/101"
```

Expected response:

HTTP 200 OK

```json
{
    "id": 101,
    "customerId": 1,
    "description": "Laptop purchase",
    "total": 799.99
}
```

Incorrect customer:

```powershell
curl.exe -i "http://localhost:8080/api/customers/2/orders/101"
```

Expected response:

HTTP 404 Not Found

The endpoint verifies resource ownership using the
supplied customer ID. Production applications would
also require authentication and authorization.

### 4. Combine Path Variables and Query Parameters

GET /api/products/{id}/category/matches

Checks whether a specific product belongs to
the requested category.

| Parameter | Location | Type | Required |
|---|---|---|---|
| id | Path | Long | Yes |
| category | Query | String | Yes |

Matching category:

```powershell
curl.exe -i "http://localhost:8080/api/products/1/category/matches?category=Electronics"
```

Expected response: HTTP 200, true.

Nonmatching category:

```powershell
curl.exe -i "http://localhost:8080/api/products/1/category/matches?category=Furniture"
```

Expected response: HTTP 200, false.

Nonexistent products return HTTP 404.
Missing or blank categories return HTTP 400.

### 5. Partially Update a Product

PATCH /api/products/{id}

Updates only the supplied product fields without
overwriting existing information.

The endpoint uses a ProductPatchRequest DTO.

| Parameter | Location | Type | Required |
|---|---|---|---|
| id | Path | Long | Yes |
| name | JSON Body | String | No |
| category | JSON Body | String | No |
| price | JSON Body | BigDecimal | No |
| stockQuantity | JSON Body | Integer | No |

The JSON request body is required.
Individual fields are optional.
Omitted or null fields remain unchanged.

Example: Update only the price.

```powershell
curl.exe --% -i -X PATCH http://localhost:8080/api/products/1 -H "Content-Type: application/json" -d "{\"price\":599.99}"
```

Expected response:

HTTP 200 OK

```json
{
    "id": 1,
    "name": "Laptop",
    "category": "Electronics",
    "price": 599.99,
    "stockQuantity": 10
}
```

Verify the database update:

```powershell
curl.exe -i "http://localhost:8080/api/products/1"
```

Validation failure example:

```powershell
curl.exe --% -i -X PATCH http://localhost:8080/api/products/1 -H "Content-Type: application/json" -d "{\"price\":-50}"
```

Expected response:

HTTP 400 Bad Request

```text
Price cannot be negative.
```

Negative stock quantities, blank names, and blank
categories are also rejected.

Nonexistent products return HTTP 404 Not Found.

## HTTP Status Codes

| Status | Meaning |
|---|---|
| 200 | Successful request |
| 201 | Resource created |
| 204 | Resource deleted successfully |
| 400 | Invalid request parameters or body |
| 404 | Requested resource not found |

## Sample Customer Orders

| Order ID | Customer ID | Description | Total |
|---|---|---|---|
| 101 | 1 | Laptop purchase | 799.99 |
| 102 | 1 | Headphones purchase | 89.99 |
| 103 | 2 | Monitor purchase | 249.99 |
| 104 | 3 | Office chair purchase | 199.99 |

## Manual Testing Results

| Test | Result |
|---|---|
| Retrieve product category | Passed |
| Retrieve nonexistent product category | Passed |
| Search by category and maximum price | Passed |
| Search using default maximum price | Passed |
| Reject negative maximum price | Passed |
| Reject missing required category | Passed |
| Search with no matching results | Passed |
| Retrieve valid customer order | Passed |
| Reject incorrect customer ownership | Passed |
| Retrieve nonexistent order | Passed |
| Combine path and query parameters | Passed |
| PATCH individual field | Passed |
| PATCH multiple fields | Passed |
| PATCH stock quantity to zero | Passed |
| Reject negative product price | Passed |
| PATCH nonexistent product | Passed |
| Verify database changes | Passed |

## Testing Evidence

Screenshots demonstrating successful API requests,
validation failures, and HTTP status codes are
available in the [evidence folder](./evidence).

## Concepts Demonstrated

- REST API development
- Path variables
- Multiple path variables
- Query parameters
- Optional parameters and default values
- JSON request bodies
- Partial resource updates
- Data Transfer Objects
- Input validation
- HTTP response status codes
- Constructor dependency injection
- Spring Data JPA derived queries
- Transaction management
- Database initialization
- Git feature branching
- Layered application architecture

## Lessons Learned

This assignment demonstrates how Spring Boot
processes incoming HTTP requests and translates
request parameters into application logic.

It also demonstrates how DTOs support partial
updates without overwriting unrelated database
fields.

The project reinforced the importance of input
validation, resource ownership checks, appropriate
HTTP responses, and separation of responsibilities.

## Future Improvements

- Automated integration testing
- PostgreSQL database integration
- Spring Security authentication and authorization
- OpenAPI and Swagger documentation
- Docker containerization
- GitHub Actions CI/CD
- AWS cloud deployment