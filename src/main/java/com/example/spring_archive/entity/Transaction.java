package com.example.spring_archive.entity;

import java.time.LocalDate;

public class Transaction {
    private Long id;
    private LocalDate recDate;
    private Double amount;
    private Long customerId;

    // Constructors
    public Transaction() {}

    public Transaction(Long id, LocalDate recDate, Double amount, Long customerId) {
        this.id = id;
        this.recDate = recDate;
        this.amount = amount;
        this.customerId = customerId;
    }

    // Getters & Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getRecDate() { return recDate; }
    public void setRecDate(LocalDate recDate) { this.recDate = recDate; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public Long getCustomerId() { return customerId; }
    public void setCustomerId(Long customerId) { this.customerId = customerId; }

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", recDate=" + recDate +
                ", amount=" + amount +
                ", customerId=" + customerId +
                '}';
    }
}