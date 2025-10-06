package com.expenseTracker.expense_tracker_application.repository;

import com.expenseTracker.expense_tracker_application.entity.Expense;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
}
