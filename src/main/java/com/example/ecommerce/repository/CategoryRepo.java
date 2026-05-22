package com.example.ecommerce.repository;

import com.example.ecommerce.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.io.Serializable;

public interface CategoryRepo extends JpaRepository<Category,Long> {
}
