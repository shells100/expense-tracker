package com.example.expensetrackerweb.model;

import java.math.BigDecimal;

public record ExpenseStatistics(BigDecimal total, long count, BigDecimal average) {
}
