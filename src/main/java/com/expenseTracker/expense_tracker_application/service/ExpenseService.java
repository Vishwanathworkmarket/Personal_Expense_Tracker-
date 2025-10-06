package com.expenseTracker.expense_tracker_application.service;

import com.expenseTracker.expense_tracker_application.dto.ExpenseDTO;

import java.util.List;

public interface ExpenseService {

    ExpenseDTO createExpense(ExpenseDTO expenseDTO);

    List<ExpenseDTO> getExpense();

    ExpenseDTO getExpenseById(Long id);

    ExpenseDTO updateExpense(Long id, ExpenseDTO expenseDTO);

    void deleteExpense(Long id);
}
