package com.example.expensetrackerapi.repository;

import com.example.expensetrackerapi.model.Expense;
import com.example.expensetrackerapi.model.ExpenseCategory;
import com.example.expensetrackerapi.model.ExpenseCreateRequest;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public class ExpenseRepository {
    private final JdbcTemplate jdbc;
    private final RowMapper<Expense> mapper;

    public ExpenseRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
        this.mapper = (r, i) -> {
            int id = r.getInt("id");
            String title = r.getString("title");
            BigDecimal price = r.getBigDecimal("price");
            ExpenseCategory category = ExpenseCategory.valueOf(r.getString("category"));
            LocalDate date = r.getDate("date").toLocalDate();
            String description = r.getString("description");

            return new Expense(id, title, price, category, date, description);
        };
    }

    public void save(ExpenseCreateRequest req) {
        String sql = "INSERT INTO expenses (title, price, category, date, description) VALUES (?, ?, ?, ?, ?)";

        jdbc.update(sql, req.title(), req.price(), req.category().name(), req.date(), req.description());
    }

    public Optional<Expense> get(int id) {
        String sql = "SELECT * FROM expenses WHERE id = ?";

        return jdbc.query(sql, mapper, id)
                .stream()
                .findFirst();
    }

    public List<Expense> getAll() {
        String sql = "SELECT * FROM expenses";

        return jdbc.query(sql, mapper);
    }

    public int update(int id, ExpenseCreateRequest req) {
        String sql = "UPDATE expenses " +
                "SET title = ?, price = ?, category = ?, date = ?, description = ? " +
                "WHERE id = ?";

        return jdbc.update(sql, req.title(), req.price(), req.category().name(), req.date(), req.description(), id);
    }

    public int delete(int id) {
        String sql = "DELETE FROM expenses WHERE ID = ?";

        return jdbc.update(sql, id);
    }
}
