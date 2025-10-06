package com.expenseTracker.expense_tracker_application.controller;

import com.expenseTracker.expense_tracker_application.dto.ExpenseDTO;
import com.expenseTracker.expense_tracker_application.dtomapper.ExpenseDTOMapper;
import com.expenseTracker.expense_tracker_application.entity.Expense;
import com.expenseTracker.expense_tracker_application.service.ExpenseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ExpenseController {

    private ExpenseService expenseService;

    public ExpenseController(ExpenseService expenseService) {
        this.expenseService = expenseService;
    }

    @PostMapping("/createExpense")
    public ExpenseDTO createExpense(@RequestBody ExpenseDTO expenseDTO) {
        ExpenseDTO expenseDTO1 = expenseService.createExpense(expenseDTO);
        return expenseDTO1;
    }

    @GetMapping("/getExpenses")
    public List<ExpenseDTO> getExpenses() {
        List<ExpenseDTO> expenseDTO = expenseService.getExpense();
        return expenseDTO;
    }

    @GetMapping("/getExpenseById/{id}")
    public ExpenseDTO getExpenseById(@PathVariable("id") Long id) {
        ExpenseDTO expenseDTO = expenseService.getExpenseById(id);
        return expenseDTO;
    }

    @PutMapping("/updateExpense/{id}")
    public ExpenseDTO updateExpense(@PathVariable("id") Long id, @RequestBody ExpenseDTO expenseDTO) {
        ExpenseDTO expenseDTO1 = expenseService.updateExpense(id, expenseDTO);
        return expenseDTO1;
    }

    @DeleteMapping("/deleteExpense/{id}")
    public void deleteExpense(@PathVariable("id") Long id) {
        expenseService.deleteExpense(id);
    }
}
