package com.example.ecommerce.service;

import com.example.ecommerce.model.Category;
import com.example.ecommerce.repository.CategoryRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {
  private final  CategoryRepo  categoryRepo;

    public Category save(Category category){
       Category savedCategory= categoryRepo.save(category);
       return savedCategory;
    }

    public List<Category> getCategory(){
       List<Category> categories = categoryRepo.findAll();
       return categories;
    }

    public void deleteCategory(Long id){
        categoryRepo.deleteById(id);
    }

    public Category updateCategory(Category ca,Long id){
         Category existingCategory= categoryRepo.findById(id).orElseThrow();
         existingCategory.setName(ca.getName());
         existingCategory.setImage(ca.getImage());
         return categoryRepo.save(existingCategory);

    }

}
