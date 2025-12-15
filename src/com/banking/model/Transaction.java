package com.banking.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;


public class Transaction {
    private String type; 
    private double amount;
    private String description;
    private LocalDateTime timestamp;
    
    public Transaction(String type, double amount, String description) {
        this.type = type;
        this.amount = amount;
        this.description = description;
        this.timestamp = LocalDateTime.now();
    }
    
    public String getType() {
        return type;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public String getDescription() {
        return description;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    @Override
    public String toString() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");
        return String.format("[%s] %-12s ₹%-10.2f - %s", 
                           timestamp.format(formatter), 
                           type, 
                           amount, 
                           description);
    }
}
