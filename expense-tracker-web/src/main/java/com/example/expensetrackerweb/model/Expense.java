package com.example.expensetrackerweb.model;

import java.math.BigDecimal;
import java.time.LocalDate;

public class Expense {
    private final int id;
    private final String title;
    private final BigDecimal price;
    private final ExpenseCategory category;
    private final LocalDate date;
    private final String description;

    public Expense(int id,
                   String title,
                   BigDecimal price,
                   ExpenseCategory category,
                   LocalDate date,
                   String description) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.category = category;
        this.date = date;
        this.description = description;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public ExpenseCategory getCategory() {
        return category;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public String getStringCategory() {
        return category.getDescription();
    }
}