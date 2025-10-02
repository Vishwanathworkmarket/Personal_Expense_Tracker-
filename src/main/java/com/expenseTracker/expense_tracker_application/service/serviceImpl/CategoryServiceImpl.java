package com.expenseTracker.expense_tracker_application.service.serviceImpl;

import com.expenseTracker.expense_tracker_application.dto.CategoryDTO;
import com.expenseTracker.expense_tracker_application.dtomapper.CategoryDTOMapper;
import com.expenseTracker.expense_tracker_application.entity.Category;
import com.expenseTracker.expense_tracker_application.repository.CategoryRepository;
import com.expenseTracker.expense_tracker_application.service.CategoryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CategoryServiceImpl implements CategoryService {

    private CategoryRepository categoryRepository;

    public CategoryServiceImpl(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    @Override
    public CategoryDTO createCategory(CategoryDTO categoryDTO) {
        Category category = CategoryDTOMapper.mapToCategoryDTO(categoryDTO);
        Category save = categoryRepository.save(category);

        return CategoryDTOMapper.maptoCategory(save);
    }

    @Override
    public CategoryDTO getCategoryById(long id) {
        Category category = categoryRepository.getReferenceById(id);
        return CategoryDTOMapper.maptoCategory(category);
    }

    @Override
    public List<CategoryDTO> getallCategories() {
        List<Category> category = categoryRepository.findAll();
       return category.stream()
                .map((categories) -> CategoryDTOMapper.maptoCategory(categories))
                .collect(Collectors.toList());
    }

    @Override
    public CategoryDTO updateCategory(long id, CategoryDTO categoryDTO) {
        Category category = categoryRepository.getReferenceById(id);
        category.setName(categoryDTO.name());
        Category updatedCategory = categoryRepository.save(category);
        return CategoryDTOMapper.maptoCategory(updatedCategory);
    }

    @Override
    public void deleteCategory(long id) {
        Category category = categoryRepository.getReferenceById(id);
        categoryRepository.delete(category);

    }


}
