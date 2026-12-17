package com.example.expensetrackerapi.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseCreateRequest(String title,
                                   BigDecimal price,
                                   ExpenseCategory category,
                                   LocalDate date,
                                   String description) {
}