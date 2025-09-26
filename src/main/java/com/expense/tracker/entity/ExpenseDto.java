package com.expense.tracker.entity;

import lombok.Data;

@Data
public class ExpenseDto {
    private String description;
    private Double amount;
}
