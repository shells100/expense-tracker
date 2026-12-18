package com.example.expensetrackerweb.service;

import com.example.expensetrackerweb.model.Expense;
import com.example.expensetrackerweb.model.ExpenseCreateRequest;
import com.example.expensetrackerweb.model.ExpenseStatistics;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestClient;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {
    private final RestClient restClient;

    public ExpenseService(RestClient restClient) {
        this.restClient = restClient;
    }

    public List<Expense> getAllExpenses(@RequestParam(required = false) String category,
                                        @RequestParam(required = false)
                                        @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate from,
                                        @RequestParam(required = false)
                                        @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate to) {
        MultiValueMap<String, String> params = makeQueryParams(category, from, to);

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/expense")
                        .queryParams(params)
                        .build())
                .retrieve()
                .body(new ParameterizedTypeReference<List<Expense>>() {
                });
    }

    public Expense getExpenseById(int id) {
        return restClient.get()
                .uri( "/expense/" + id)
                .retrieve()
                .body(Expense.class);
    }

    public void sendExpense(@RequestBody ExpenseCreateRequest req) {
        restClient.post()
                .uri("/expense")
                .body(req)
                .retrieve()
                .toBodilessEntity();
    }

    public void changeExpense(int id, @RequestBody ExpenseCreateRequest req) {
        restClient.put()
                .uri("/expense/" + id)
                .body(req)
                .retrieve()
                .toBodilessEntity();
    }

    public void deleteExpense(int id) {
        restClient.delete()
                .uri("/expense/" + id)
                .retrieve()
                .toBodilessEntity();
    }

    public ExpenseStatistics getStatistics(@RequestParam(required = false) String category,
                                           @RequestParam(required = false)
                                           @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate from,
                                           @RequestParam(required = false)
                                           @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate to) {
        MultiValueMap<String, String> params = makeQueryParams(category, from, to);

        return restClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/expense/statistics")
                        .queryParams(params)
                        .build())
                .retrieve()
                .body(ExpenseStatistics.class);
    }

    private MultiValueMap<String, String> makeQueryParams(String category, LocalDate from, LocalDate to) {
        MultiValueMap<String, String> params = new LinkedMultiValueMap<>();

        if (category != null) {
            params.add("category", category);
        }

        if (from != null) {
            params.add("from", from.toString());
        }

        if (to != null) {
            params.add("to", to.toString());
        }

        return params;
    }
}
