package com.example.productapi.controller;

import com.example.productapi.entity.Product;
import com.example.productapi.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
public class ProductController {

    @Autowired
    private ProductRepository repository;

    // Insert product
    @PostMapping
    public Product addProduct(@RequestBody Product product){
        return repository.save(product);
    }

    // Search by category
    @GetMapping("/category/{category}")
    public List<Product> getByCategory(@PathVariable String category){
        return repository.findByCategory(category);
    }

    // Filter by price range
    @GetMapping("/filter")
    public List<Product> filterPrice(@RequestParam double min,
                                     @RequestParam double max){
        return repository.findByPriceBetween(min,max);
    }

    // Sort products
    @GetMapping("/sorted")
    public List<Product> sortedProducts(){
        return repository.findAllSortedByPrice();
    }

    // Expensive products
    @GetMapping("/expensive/{price}")
    public List<Product> expensive(@PathVariable double price){
        return repository.findExpensiveProducts(price);
    }
}