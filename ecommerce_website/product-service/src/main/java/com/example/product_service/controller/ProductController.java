package com.example.product_service.controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/v1/products")
public class ProductController{
   
    // GET: http://localhost:8081/api/v1/products
    @GetMapping
    public String getAllProducts() {
        return "Fetched all products!";
    }
    
    // GET: http://localhost:8081/api/v1/products/1
    @GetMapping("/{id}")
    public String getProductById(@PathVariable Long id) {
        return "Product with ID " + id + " fetched!";
    }
    
    // POST: http://localhost:8081/api/v1/products
    @PostMapping
    public String createProduct() {
        return "Product created!";
    }
    
    // DELETE: http://localhost:8081/api/v1/products/1
    @DeleteMapping("/{id}")
    public String deleteProduct(@PathVariable Long id)
    {
        return "Product with ID "+ id + " deleted!";
    }
   
}