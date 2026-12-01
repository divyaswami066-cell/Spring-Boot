package com.example.demo.Controller;

import org.springframework.web.bind.annotation.*;

@RestController
public class Product1Controller {

    @GetMapping("/products")
    public String getAllProducts() {
        return "All products displayed";
    }

    @GetMapping("/products/{id}")
    public String getProductById(@PathVariable int id) {
        return "Product ID: " + id;
    }

    @PostMapping("/products")
    public String addProduct(@RequestBody String product) {
        return "Product added successfully: " + product;
    }

    @PutMapping("/products/{id}")
    public String updateProduct(
            @PathVariable int id,
            @RequestBody String product) {
        return "Product ID: " + id
                + " updated successfully: " + product;
    }

    @DeleteMapping("/products/{id}")
    public String deleteProduct(@PathVariable int id) {
        return "Product ID: " + id + " deleted successfully";
    }
}
