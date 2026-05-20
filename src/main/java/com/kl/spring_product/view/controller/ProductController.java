package com.kl.spring_product.view.controller;

import com.kl.spring_product.entity.Product;
import com.kl.spring_product.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    @Autowired
    private ProductService productService;

    // List Products
    @GetMapping()
    public List<Product> getProducts(){
        return productService.getProducts();
    }

    // Get Product by ID
    @GetMapping("/{id}")
    public Optional<Product> getById(@PathVariable Integer id){
        return productService.getById(id);
    }

    // Create Product
    @PostMapping()
    public Product add(@RequestBody Product product){
        return productService.add(product);
    }

    // Delete Product
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id){
        productService.delete(id);
    }

    // Update Product
    @PutMapping("/{id}")
    public Product update(@RequestBody Product product, @PathVariable Integer id){
        return productService.update(product, id);
    }
}