package com.expenseTracker.expense_tracker_application.dtomapper;

import com.expenseTracker.expense_tracker_application.dto.CategoryDTO;
import com.expenseTracker.expense_tracker_application.dto.ExpenseDTO;
import com.expenseTracker.expense_tracker_application.entity.Category;
import com.expenseTracker.expense_tracker_application.entity.Expense;

public class ExpenseDTOMapper {

    public static Expense mapToExpense(ExpenseDTO expenseDTO) {
        Category category = new Category();
        category.setId(expenseDTO.categorydto().id());

        // Pass through the (nullable) id; when null, JPA will INSERT (persist)
        return new Expense(
                expenseDTO.id(),           // null => persist; non-null => merge
                expenseDTO.amount(),
                expenseDTO.expenseDate(),
                category
        );
    }

    public static ExpenseDTO mapToExpenseDto(Expense expense) {
        return new ExpenseDTO(
                expense.getId(),
                expense.getAmount(),
                expense.getExpenseDate(),
                new CategoryDTO(
                        expense.getCategory().getId(),
                        expense.getCategory().getName()
                )
        );
    }

}
