package org.example.lab11.Service;


import lombok.RequiredArgsConstructor;
import org.example.lab11.ApiResponse.ApiException;
import org.example.lab11.Model.Category;
import org.example.lab11.Repository.CategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public List<Category> getCategories(){
        return categoryRepository.findAll();
    }

    public void addCategory(Category category){
        categoryRepository.save(category);
    }

    public void deleteCategory(Integer id){
        Category category = categoryRepository.findCategoryById(id);
        if(category == null){
            throw new ApiException("Category not found");
        }
        categoryRepository.deleteById(id);
    }
    public void updateCategory(Integer id,Category category){
        Category oldCategory = categoryRepository.findCategoryById(id);
        if(oldCategory == null){
            throw new ApiException("Category not found");
        }
        categoryRepository.save(category);
    }

}
