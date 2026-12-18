package com.example.expensetrackerapi.service;

import com.example.expensetrackerapi.exception.ExpenseNotFoundException;
import com.example.expensetrackerapi.exception.InvalidDateException;
import com.example.expensetrackerapi.exception.InvalidPriceException;
import com.example.expensetrackerapi.model.Expense;
import com.example.expensetrackerapi.model.ExpenseCreateRequest;
import com.example.expensetrackerapi.model.ExpenseStatistics;
import com.example.expensetrackerapi.repository.ExpenseRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Logger;

@Service
public class ExpenseService {
    private final ExpenseRepository repository;
    private final Logger logger = Logger.getLogger(this.getClass().getName());

    public ExpenseService(ExpenseRepository repository) {
        this.repository = repository;
    }

    public void addExpense(ExpenseCreateRequest req) {
        if (req.price().compareTo(BigDecimal.ZERO) <= 0) {
            logger.warning("ОШИБКА ПРИ ДОБАВЛЕНИИ РАСХОДА");
            throw new InvalidPriceException("Цена меньше или равна нулю");
        } else if (req.date().isAfter(LocalDate.now())) {
            logger.warning("ОШИБКА ПРИ ДОБАВЛЕНИИ РАСХОДА");
            throw new InvalidDateException("Дата позднее текущей");
        }

        repository.save(req);
        logger.info("Добавлен расход " + req);
    }

    public Expense getExpenseById(int id) {
        logger.info("Получение расхода по " + id);
        return repository.get(id).orElseThrow(() -> new ExpenseNotFoundException("Расход не найден"));
    }

    public List<Expense> getAllExpenses() {
        logger.info("Получение всех расходов");
        return repository.getAll();
    }

    public ExpenseStatistics getExpenseStatistics(String category, LocalDate from, LocalDate to) {
        return repository.getStatistic(category, from, to);
    }

    public void updateExpenseById(int id, ExpenseCreateRequest req) {
        if (req.price().compareTo(BigDecimal.ZERO) <= 0) {
            logger.warning("ОШИБКА ПРИ ДОБАВЛЕНИИ РАСХОДА");
            throw new InvalidPriceException("Цена меньше или равна нулю");
        } else if (req.date().isAfter(LocalDate.now())) {
            logger.warning("ОШИБКА ПРИ ДОБАВЛЕНИИ РАСХОДА");
            throw new InvalidDateException("Дата позднее текущей");
        }

        int i = repository.update(id, req);

        if (i == 0) {
            logger.warning("ЗАПИСЬ НЕ НАЙДЕНА");
            throw new ExpenseNotFoundException("Запись не найдена");
        }

        logger.info("Запись " + id + " заменена на " + req);
    }

    public void deleteExpenseById(int id) {
        int i = repository.delete(id);

        if (i == 0) {
            logger.warning("ЗАПИСЬ НЕ НАЙДЕНА");
            throw new ExpenseNotFoundException("Запись не найдена");
        }

        logger.info("Запись " + id + " удалена");
    }

    public List<Expense> getExpensesByFilter(String category, LocalDate from, LocalDate to) {
        return repository.getByFilter(category, from, to);
    }
}
