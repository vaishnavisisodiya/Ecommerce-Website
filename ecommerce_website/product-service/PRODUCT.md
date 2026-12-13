product-service/
└── src/
    └── main/
        ├── java/
        │   └── com/example/product_service/
        │       ├── ProductServiceApplication.java   <-- Main entry point
        │       ├── controller/                      <-- Handles HTTP requests & responses (API endpoints)
        │       │   └── ProductController.java
        │       ├── service/                         <-- Business logic & rules
        │       │   └── ProductService.java
        │       ├── repository/                      <-- Database queries (Spring Data JPA)
        │       │   └── ProductRepository.java
        │       ├── model/ (or entity/)              <-- Database tables (JPA Entities)
        │       │   └── Product.java
        │       ├── dto/                             <-- Data Transfer Objects (request/response payloads)
        │       │   ├── ProductRequest.java
        │       │   └── ProductResponse.java
        │       └── exception/                       <-- Custom errors & global exception handler
        │           └── GlobalExceptionHandler.java
        └── resources/
            └── application.properties               <-- Port, DB credentials, Eureka config
