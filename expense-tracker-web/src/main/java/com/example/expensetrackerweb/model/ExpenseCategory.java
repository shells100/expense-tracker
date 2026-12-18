package com.example.expensetrackerweb.model;

public enum ExpenseCategory {
    PRODUCT("Продукты"),
    VEHICLE("Транспорт"),
    HOME("Жильё"),
    ENTERTAINMENT("Развлечения"),
    HEALTH("Здоровье"),
    EDUCATION("Обучение"),
    OTHER("Прочее");

    private final String description;

    ExpenseCategory(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}
