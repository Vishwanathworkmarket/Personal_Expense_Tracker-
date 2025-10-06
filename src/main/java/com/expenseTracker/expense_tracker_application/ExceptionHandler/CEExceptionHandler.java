package com.expenseTracker.expense_tracker_application.ExceptionHandler;

import com.expenseTracker.expense_tracker_application.Exception.NotFoundException;
import com.expenseTracker.expense_tracker_application.entity.Category;
import com.expenseTracker.expense_tracker_application.entity.Expense;
import com.expenseTracker.expense_tracker_application.errorResponse.ErrorResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDate;

@ControllerAdvice
public class CEExceptionHandler {

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> ceExceptionHandler(NotFoundException exc, Category category, Expense expense, HttpServletRequest request){
        ErrorResponse error = new ErrorResponse();
        error.setError("Not found" + exc.getMessage());
        error.setTimestamp(LocalDate.now());
        error.setPath(request.getRequestURI());
        error.setStatus(HttpStatus.NOT_FOUND);

        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler
    public ResponseEntity<ErrorResponse> genericExceptionHandler(Exception exc, Category category, Expense expense, HttpServletRequest request){
        ErrorResponse error = new ErrorResponse();
        error.setError("Not found" + exc.getMessage());
        error.setTimestamp(LocalDate.now());
        error.setPath(request.getRequestURI());
        error.setStatus(HttpStatus.INTERNAL_SERVER_ERROR);

        return new ResponseEntity<>(error, HttpStatus.INTERNAL_SERVER_ERROR);
    }

}
