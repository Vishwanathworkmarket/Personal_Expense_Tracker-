package com.expenseTracker.expense_tracker_application.service.serviceImpl;

import com.expenseTracker.expense_tracker_application.dto.ExpenseDTO;
import com.expenseTracker.expense_tracker_application.dtomapper.ExpenseDTOMapper;
import com.expenseTracker.expense_tracker_application.entity.Expense;
import com.expenseTracker.expense_tracker_application.repository.ExpenseRepository;
import com.expenseTracker.expense_tracker_application.service.ExpenseService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ExpenseServieImpl implements ExpenseService {

    private ExpenseRepository expenseRepository;

    public ExpenseServieImpl(ExpenseRepository expenseRepository) {
        this.expenseRepository = expenseRepository;
    }

    @Override
    public ExpenseDTO createExpense(ExpenseDTO expenseDTO) {
        Expense expense = ExpenseDTOMapper.mapToExpense(expenseDTO);
        Expense save = expenseRepository.save(expense);
        return ExpenseDTOMapper.mapToExpenseDto(save);
    }


    @Override
    public List<ExpenseDTO> getExpense() {
        List<Expense> expenses = expenseRepository.findAll();
        return expenses.stream()
                .map((expense) -> ExpenseDTOMapper.mapToExpenseDto(expense))
                .collect(Collectors.toList());
    }

    @Override
    public ExpenseDTO getExpenseById(Long id) {
        Expense expenseDTO = expenseRepository.getReferenceById(id);
        return ExpenseDTOMapper.mapToExpenseDto(expenseDTO);
    }

    @Override
    public ExpenseDTO updateExpense(Long id, ExpenseDTO expenseDTO ) {
        Expense expense = expenseRepository.getReferenceById(id);
       expense.setAmount(expenseDTO.amount());
       //expense.setExpenseDate(expenseDTO.expenseDate());
       Expense updatedExpense = expenseRepository.save(expense);
       return ExpenseDTOMapper.mapToExpenseDto(updatedExpense);
    }

    @Override
    public void deleteExpense(Long id) {
        Expense expense = expenseRepository.getReferenceById(id);
        expenseRepository.delete(expense);

    }


}
