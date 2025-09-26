package com.expense.tracker.controller;

import com.expense.tracker.entity.Expense;
import com.expense.tracker.entity.ExpenseDto;
import com.expense.tracker.service.ExpenseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/expense")
public class ExpenseController {

    @Autowired
    private ExpenseService expenseService;

    @PostMapping("/add")
    public ResponseEntity<?> addExpense(@RequestBody ExpenseDto expenseDto){
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(expenseService.save(expenseDto));
    }

    @GetMapping("/list")
    public ResponseEntity<?> getExpenses(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseService.findAll());
    }

    @GetMapping("/summary")
    public ResponseEntity<?> getSummary(){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseService.getSummary());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteExpense(@PathVariable Long id){
        expenseService.deleteById(id);
        return ResponseEntity
                .status(HttpStatus.NO_CONTENT)
                .build();
    }

    @GetMapping(value = "/summary", params = {"month", "year"})
    public ResponseEntity<?> getSummaryOfMonth(@RequestParam int month, @RequestParam int year){
        return ResponseEntity
                .status(HttpStatus.OK)
                .body(expenseService.findSummaryByMonth(month, year));
    }
}
