package com.example.ExpenseTracker.Service;

import com.example.ExpenseTracker.Model.Expense;
import com.example.ExpenseTracker.Repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ExpenseService {


    @Autowired
    ExpenseRepository repo;

    public Expense addExpense(Expense e) {
        return repo.save(e);
    }

    public List<Expense> getAllExpenses() {
        return repo.findAll();
    }

    public Expense getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public void deleteById(Long id) {
        repo.deleteById(id);
    }

    public List<Expense> getByCategory(String category) {
        return repo.findByCategory(category);
    }

    public Double getMonthlyTotal(int month, int year) {
        List<Expense> expenses = repo.findAll();
        double total = 0.0;
        for (Expense e : expenses) {
            if (e.getDate().getMonthValue() == month && e.getDate().getYear() == year) {
                total = total + e.getAmount();
            }
        }

        return total;
    }
}
