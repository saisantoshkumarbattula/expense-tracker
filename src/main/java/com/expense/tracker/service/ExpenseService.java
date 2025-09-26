package com.expense.tracker.service;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.entity.ExpenseDto;
import com.expense.tracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExpenseService {
    @Autowired
    private ExpenseRepository expenseRepository;

    public Expense save(ExpenseDto expenseDto) {
        Expense expense = new Expense(expenseDto.getAmount(), expenseDto.getDescription());
        return expenseRepository.save(expense);
    }

    public List<Expense> findAll() {
        return expenseRepository.findAll();
    }

    public String getSummary() {
        return "# Total expenses: $" + expenseRepository.getTotalAmount();
    }

    public void deleteById(Long id) {
        expenseRepository.deleteById(id);
    }

    public String  findSummaryByMonth(int month, int year) {
        return "# Total expenses: $" + expenseRepository.getTotalAmountInMonth(month, year);
    }
}
