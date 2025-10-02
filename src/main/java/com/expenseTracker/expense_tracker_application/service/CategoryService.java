package com.expenseTracker.expense_tracker_application.service;

import com.expenseTracker.expense_tracker_application.dto.CategoryDTO;

import java.util.List;

public interface CategoryService {

    CategoryDTO createCategory(CategoryDTO categoryDTO);

    CategoryDTO getCategoryById(long id);

    List<CategoryDTO> getallCategories();

    CategoryDTO updateCategory(long id, CategoryDTO categoryDTO);

    void deleteCategory(long id);

}
