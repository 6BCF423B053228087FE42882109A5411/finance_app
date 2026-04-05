package com.zorvyn.financeapp.controller;

import com.zorvyn.financeapp.entity.Transaction;
import com.zorvyn.financeapp.entity.Type;
import com.zorvyn.financeapp.service.TransactionService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @PostMapping
    public Transaction create(@RequestBody Transaction t) {
        return service.create(t);
    }

    @GetMapping
    public List<Transaction> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public Transaction getById(@PathVariable Long id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        service.delete(id);
        return "Deleted successfully";
    }
    @GetMapping("/dashboard/summary")
    public Map<String, Double> getSummary() {
        return service.getSummary();
    }
    @GetMapping("/filter")
    public List<Transaction> filter(
            @RequestParam(required = false) Type type,
            @RequestParam(required = false) String category) {

        if (type != null) return service.getByType(type);
        if (category != null) return service.getByCategory(category);

        return service.getAll();
    }
    @GetMapping("/date-range")
    public List<Transaction> getByDateRange(
            @RequestParam String start,
            @RequestParam String end) {

        return service.getByDateRange(LocalDate.parse(start), LocalDate.parse(end));
    }
}
