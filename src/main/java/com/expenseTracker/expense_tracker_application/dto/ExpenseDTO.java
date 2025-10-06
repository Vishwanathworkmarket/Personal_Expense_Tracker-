package com.expenseTracker.expense_tracker_application.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseDTO(Long id,
                         BigDecimal amount,
                         LocalDate expenseDate,
                         CategoryDTO categorydto) {

}
