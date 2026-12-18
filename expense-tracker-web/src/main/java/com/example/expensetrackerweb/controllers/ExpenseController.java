package com.example.expensetrackerweb.controllers;

import com.example.expensetrackerweb.model.ExpenseCreateRequest;
import com.example.expensetrackerweb.service.ExpenseService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
public class ExpenseController {
    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @GetMapping("/")
    public String getExpenses(@RequestParam(required = false) String category,
                             @RequestParam(required = false)
                             @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate from,
                             @RequestParam(required = false)
                                 @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate to,
                             Model page) {
        page.addAttribute("expensesList", service.getAllExpenses(category, from, to));
        page.addAttribute("statistic", service.getStatistics(category, from, to));

        return "main.html";
    }

    @PostMapping("/delete/{id}")
    public String deleteExpense(@PathVariable int id) {
        service.deleteExpense(id);

        return "redirect:/";
    }

    @GetMapping("/update/{id}")
    public String updateExpense(@PathVariable int id,
                                Model page) {
        page.addAttribute("expense", service.getExpenseById(id));

        return "update.html";
    }

    @PostMapping("/update")
    public String addExpense(@RequestBody ExpenseCreateRequest req) {
        service.sendExpense(req);

        return "redirect:/";
    }

//    @GetMapping("/expense/{id}")
//    public String getExpense(@PathVariable int id,
//                             Model page) {
//        page.addAttribute("expense", service.getExpenseById(id));
//
//        return "main.html";
//    }
}
