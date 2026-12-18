package com.example.expensetrackerapi.controllers;

import com.example.expensetrackerapi.model.Expense;
import com.example.expensetrackerapi.model.ExpenseCreateRequest;
import com.example.expensetrackerapi.model.ExpenseStatistics;
import com.example.expensetrackerapi.service.ExpenseService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
public class ExpenseController {
    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @PostMapping("/expense")
    public ResponseEntity<String> addExpense(@RequestBody ExpenseCreateRequest req) {
        service.addExpense(req);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body("Расход успешно создан");
    }

    @GetMapping(path = "/expense", params = {"!category", "!from", "!to"})
    public ResponseEntity<List<Expense>> getAllExpenses() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getAllExpenses());
    }

    @GetMapping("/expense")
    public ResponseEntity<List<Expense>> getAllExpensesByFilter(@RequestParam(required = false) String category,
                                                                @RequestParam(required = false)
                                                                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
                                                                @RequestParam(required = false)
                                                                    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getExpensesByFilter(category, from, to));
    }

    @GetMapping("/expense/statistics")
    public ResponseEntity<ExpenseStatistics> getExpenseStatistics(@RequestParam(required = false) String category,
                                                                  @RequestParam(required = false)
                                                                @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate from,
                                                                  @RequestParam(required = false)
                                                                @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate to) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getExpenseStatistics(category, from, to));
    }

    @GetMapping("/expense/{id}")
    public ResponseEntity<Expense> getExpenseById(@PathVariable int id) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(service.getExpenseById(id));
    }

    @PutMapping("/expense/{id}")
    public ResponseEntity<String> updateExpenseById(@PathVariable int id,
                                                    @RequestBody ExpenseCreateRequest req) {
        service.updateExpenseById(id, req);

        return ResponseEntity.status(HttpStatus.OK)
                .body("Успешное обновление");
    }

    @DeleteMapping("/expense/{id}")
    public ResponseEntity<Void> deleteExpenseById(@PathVariable int id) {
        service.deleteExpenseById(id);

        return ResponseEntity.noContent().build();
    }
}
