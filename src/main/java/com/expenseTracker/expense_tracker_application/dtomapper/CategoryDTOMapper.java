package com.expenseTracker.expense_tracker_application.dtomapper;

import com.expenseTracker.expense_tracker_application.dto.CategoryDTO;
import com.expenseTracker.expense_tracker_application.entity.Category;

public class CategoryDTOMapper {

    public static Category mapToCategoryDTO(CategoryDTO categoryDTO) {
        return new Category(
                categoryDTO.id(),
                categoryDTO.name()
        );
    }

    public static CategoryDTO maptoCategory(Category category) {
        return new CategoryDTO(
                category.getId(),
                category.getName()
        );
    }

}
