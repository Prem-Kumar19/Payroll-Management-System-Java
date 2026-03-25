package com.payroll.models;

import java.time.LocalDateTime;

public class Transaction {
    private int empId;
    private double amount;
    private String type;
    private LocalDateTime time;

    public Transaction(int empId, double amount, String type) {
        this.empId = empId;
        this.amount = amount;
        this.type = type;
        this.time = LocalDateTime.now();
    }

    @Override
    public String toString() {
        return "Transaction [empId=" + empId +
               ", amount=" + amount +
               ", type=" + type +
               ", time=" + time + "]";
    }
}
