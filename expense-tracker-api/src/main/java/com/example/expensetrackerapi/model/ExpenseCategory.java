package com.example.expensetrackerapi.model;

import com.fasterxml.jackson.annotation.JsonCreator;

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

    @JsonCreator
    public static ExpenseCategory fromDescription(String str) {
        for (ExpenseCategory e : values()) {
            if (e.getDescription().equals(str)) {
                return e;
            }
        }

        return null;
    }
}
