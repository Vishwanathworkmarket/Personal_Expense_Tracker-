package com.expenseTracker.expense_tracker_application.controller;

import com.expenseTracker.expense_tracker_application.dto.CategoryDTO;
import com.expenseTracker.expense_tracker_application.entity.Category;
import com.expenseTracker.expense_tracker_application.service.CategoryService;
import com.expenseTracker.expense_tracker_application.service.serviceImpl.CategoryServiceImpl;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CategoryController {

    private CategoryService categoryService;

    public CategoryController(CategoryService categoryService) {
        this.categoryService = categoryService;
    }

    @PostMapping("/createCategory")
    public ResponseEntity<CategoryDTO> createCategory(@RequestBody CategoryDTO categoryDTO) {
        CategoryDTO category = categoryService.createCategory(categoryDTO);
        return new ResponseEntity<>(category, HttpStatus.CREATED);
    }

    @GetMapping("/getCategoryById/{id}")
    public CategoryDTO getCategoryById(@PathVariable("id") int id) {
        CategoryDTO categoryDTO = categoryService.getCategoryById(id);
        return categoryDTO;
    }

    @GetMapping("/getAllCategories")
    public List<CategoryDTO> getAllCategories() {
        List<CategoryDTO> categoryDTO = categoryService.getallCategories();
        return categoryDTO;
    }

    @PutMapping("/updateCategory/{id}")
    public CategoryDTO updatCategory(@PathVariable("id") int id, @RequestBody CategoryDTO categoryDTO) {
        CategoryDTO category = categoryService.updateCategory(id, categoryDTO);
        return category;
    }

    @DeleteMapping("/deleteCategory/{id}")
    public void deleteCategory(@PathVariable("id") int id) {
        categoryService.deleteCategory(id);
    }
}
