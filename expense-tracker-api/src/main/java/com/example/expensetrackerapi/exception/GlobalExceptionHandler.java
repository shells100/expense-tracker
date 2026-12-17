package com.example.expensetrackerapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(ExpenseNotFoundException.class)
    public ResponseEntity<String> expenseNotFound() {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Несуществующий расход");
    }

    @ExceptionHandler(InvalidDateException.class)
    public ResponseEntity<String> invalidDate() {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Дата позже нынешней");
    }

    @ExceptionHandler(InvalidPriceException.class)
    public ResponseEntity<String> invalidPrice() {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body("Отрицательная или нулевая цена");
    }
}
