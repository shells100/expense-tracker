package com.example.expensetrackerapi.model;

import java.math.BigDecimal;

public record ExpenseStatistics(BigDecimal total, long count, BigDecimal average) {
}
