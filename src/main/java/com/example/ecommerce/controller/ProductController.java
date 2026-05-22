package com.example.ecommerce.controller;


import com.example.ecommerce.model.Product;
import com.example.ecommerce.service.ProductService;
import com.fasterxml.jackson.annotation.JsonBackReference;
import lombok.RequiredArgsConstructor;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor

public class ProductController {

    private final ProductService productService;

    @GetMapping
    public ResponseEntity<List<Product>> getProducts() {

        List<Product> products = productService.getProducts();

        return ResponseEntity.ok(products);

    }

    @PostMapping
    public ResponseEntity<Product> saveProduct(
            @RequestBody Product product
    ) {

        Product savedProduct =
                productService.save(product);

        return ResponseEntity.ok(savedProduct);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(
            @PathVariable Long id
    ) {

        productService.deleteProduct(id);

        return ResponseEntity.ok("Product deleted");

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Product> updateProduct(
            @RequestBody Product product,
            @PathVariable Long id
    ) {

        Product updatedProduct =
                productService.updateProduct(product, id);

        return ResponseEntity.ok(updatedProduct);

    }

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProductById(
            @PathVariable Long id
    ) {
        productService.getProductById(id);
        return ResponseEntity.ok(productService.getProductById(id));

    }

}
