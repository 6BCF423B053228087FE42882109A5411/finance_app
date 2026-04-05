package com.zorvyn.financeapp.repository;

import com.zorvyn.financeapp.entity.Transaction;
import com.zorvyn.financeapp.entity.Type;
import com.zorvyn.financeapp.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.LocalDate;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    List<Transaction> findByType(Type type);

    List<Transaction> findByCategory(String category);


    List<Transaction> findByDateBetween(LocalDate start, LocalDate end);
    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = 'INCOME'")
    Double getTotalIncome();

    @Query("SELECT SUM(t.amount) FROM Transaction t WHERE t.type = 'EXPENSE'")
    Double getTotalExpense();

    @Query("SELECT t.category, SUM(t.amount) FROM Transaction t GROUP BY t.category")
    List<Object[]> getCategoryWise();
    List<Transaction> findByUser(User user);


}
