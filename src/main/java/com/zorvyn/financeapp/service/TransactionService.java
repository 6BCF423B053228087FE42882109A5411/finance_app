package com.zorvyn.financeapp.service;

import com.zorvyn.financeapp.entity.Role;
import com.zorvyn.financeapp.entity.Transaction;
import com.zorvyn.financeapp.entity.Type;
import com.zorvyn.financeapp.entity.User;
import com.zorvyn.financeapp.repository.TransactionRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class TransactionService {

    private final TransactionRepository repo;

    public TransactionService(TransactionRepository repo) {
        this.repo = repo;
    }

    public Transaction create(Transaction t) {
        return repo.save(t);
    }

    public List<Transaction> getAll() {
        return repo.findAll();
    }

    public Transaction getById(Long id) {
        return repo.findById(id).orElseThrow();
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public Map<String, Double> getSummary() {
        Double income = repo.getTotalIncome();
        Double expense = repo.getTotalExpense();

        if (income == null) income = 0.0;
        if (expense == null) expense = 0.0;

        Double balance = income - expense;

        Map<String, Double> result = new HashMap<>();
        result.put("totalIncome", income);
        result.put("totalExpense", expense);
        result.put("netBalance", balance);

        return result;
    }
    public Transaction create(Transaction t, User user) {
        if (user.getRole() == Role.VIEWER) {
            throw new RuntimeException("Viewer cannot create transactions");
        }
        return repo.save(t);
    }
    public List<Transaction> getByType(Type type) {
        return repo.findByType(type);
    }

    public List<Transaction> getByCategory(String category) {
        return repo.findByCategory(category);
    }
    public List<Transaction> getUserTransactions(User user) {
        return repo.findByUser(user);

    }
    public List<Transaction> getByDateRange(LocalDate start, LocalDate end) {
        return repo.findByDateBetween(start, end);
    }
}
