package com.expense.tracker.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Date;

@Entity
@Data
@NoArgsConstructor
public class Expense {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDateTime date;
    private String description;
    private Double amount;

    public Expense(double amount, String description){
        this.date = LocalDateTime.now();
        this.amount = amount;
        this.description = description;
    }

    public Expense(String description, double amount){
        this.date = LocalDateTime.now();
        this.amount = amount;
        this.description = description;
    }
}
