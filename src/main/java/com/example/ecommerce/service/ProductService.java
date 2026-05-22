package com.example.ecommerce.service;

import com.example.ecommerce.model.Category;
import com.example.ecommerce.model.Product;
import com.example.ecommerce.repository.CategoryRepo;
import com.example.ecommerce.repository.ProductRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepo productRepo;

    private final CategoryRepo categoryRepo;

    public Product save(Product product) {

        Long categoryId =product.getCategory().getId();

        Category category = categoryRepo.findById(categoryId).orElseThrow(() -> new RuntimeException("Category not found"));

        product.setCategory(category);

        return productRepo.save(product);

    }


    public List<Product> getProducts() {

        return productRepo.findAll();

    }

    public void deleteProduct(Long id) {

        productRepo.deleteById(id);

    }

    public Product updateProduct(Product product, Long id) {

        Product existingProduct = productRepo.findById(id).orElseThrow(() -> new RuntimeException(
                "Product not found"));

        existingProduct.setTitle(product.getTitle());

        existingProduct.setPrice(product.getPrice());

        existingProduct.setDescription(product.getDescription());

        existingProduct.setImage(product.getImage());

        existingProduct.setStock(product.getStock());

        existingProduct.setCategory(product.getCategory());

        return productRepo.save(existingProduct);

    }

    public Product getProductById(Long id) {
        return productRepo.findById(id).orElseThrow(() -> new RuntimeException());
    }
}

