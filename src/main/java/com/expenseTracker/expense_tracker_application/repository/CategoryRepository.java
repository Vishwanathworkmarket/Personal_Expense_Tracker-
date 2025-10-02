package com.expenseTracker.expense_tracker_application.repository;

import com.expenseTracker.expense_tracker_application.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CategoryRepository extends JpaRepository<Category, Long> {



}
