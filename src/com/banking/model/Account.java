package com.banking.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    private String accountNumber;
    private String accountHolderName;
    private double balance;
    private LocalDateTime createdDate;
    private List<Transaction> transactionHistory;
    
    public Account(String accountNumber, String accountHolderName, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.createdDate = LocalDateTime.now();
        this.transactionHistory = new ArrayList<>();
        
        if (initialBalance > 0) {
            transactionHistory.add(new Transaction("DEPOSIT", initialBalance, "Initial Deposit"));
        }
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getAccountHolderName() {
        return accountHolderName;
    }
    
    public double getBalance() {
        return balance;
    }
    
    public LocalDateTime getCreatedDate() {
        return createdDate;
    }
    
    public List<Transaction> getTransactionHistory() {
        return new ArrayList<>(transactionHistory);
    }
    
    protected void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        
        balance += amount;
        transactionHistory.add(new Transaction("DEPOSIT", amount, "Cash Deposit"));
        System.out.println("Deposit successful! Amount: ₹" + amount);
    }
    
    public abstract boolean withdraw(double amount);
   
    public abstract void applyMonthlyCharges();
    
    public abstract String getAccountType();
   
    public void displayAccountInfo() {
        System.out.println("\n========== Account Information ==========");
        System.out.println("Account Type: " + getAccountType());
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + accountHolderName);
        System.out.printf("Current Balance: ₹%.2f%n", balance);
        System.out.println("Account Created: " + createdDate.toLocalDate());
        System.out.println("=========================================\n");
    }
    
    // Display transaction history
    public void displayTransactionHistory() {
        System.out.println("\n========== Transaction History ==========");
        System.out.println("Account: " + accountNumber + " (" + accountHolderName + ")");
        System.out.println("-----------------------------------------");
        
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions yet.");
        } else {
            for (Transaction transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
        System.out.println("=========================================\n");
    }
    
    // Add transaction to history
    protected void addTransaction(String type, double amount, String description) {
        transactionHistory.add(new Transaction(type, amount, description));
    }
}
