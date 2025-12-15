package com.banking.service;

import com.banking.model.*;
import java.util.HashMap;
import java.util.Map;
import java.util.ArrayList;
import java.util.List;

/**
 * Banking System Manager - Central system to manage all accounts
 * Demonstrates: Polymorphism, Encapsulation
 */
public class BankingSystem {
    private Map<String, Account> accounts; // Store all accounts
    private Map<String, Customer> customers; // Store all customers
    private int accountCounter;
    private int customerCounter;
    
    public BankingSystem() {
        this.accounts = new HashMap<>();
        this.customers = new HashMap<>();
        this.accountCounter = 1000;
        this.customerCounter = 100;
    }
    
    /**
     * Generate unique account number
     */
    private String generateAccountNumber() {
        return "ACC" + (++accountCounter);
    }
    
    /**
     * Generate unique customer ID
     */
    private String generateCustomerId() {
        return "CUST" + (++customerCounter);
    }
    
    /**
     * Create a new customer
     */
    public Customer createCustomer(String name, String email, String phoneNumber, String address) {
        String customerId = generateCustomerId();
        Customer customer = new Customer(customerId, name, email, phoneNumber, address);
        customers.put(customerId, customer);
        System.out.println("Customer created successfully! Customer ID: " + customerId);
        return customer;
    }
    
    /**
     * Create a Savings Account - Demonstrates Polymorphism
     */
    public Account createSavingsAccount(String accountHolderName, double initialBalance) {
        try {
            String accountNumber = generateAccountNumber();
            Account account = new SavingsAccount(accountNumber, accountHolderName, initialBalance);
            accounts.put(accountNumber, account);
            System.out.println("\n✓ Savings Account created successfully!");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder: " + accountHolderName);
            System.out.printf("Initial Balance: ₹%.2f%n", initialBalance);
            return account;
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating account: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Create a Current Account - Demonstrates Polymorphism
     */
    public Account createCurrentAccount(String accountHolderName, double initialBalance) {
        try {
            String accountNumber = generateAccountNumber();
            Account account = new CurrentAccount(accountNumber, accountHolderName, initialBalance);
            accounts.put(accountNumber, account);
            System.out.println("\n✓ Current Account created successfully!");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Account Holder: " + accountHolderName);
            System.out.printf("Initial Balance: ₹%.2f%n", initialBalance);
            return account;
        } catch (IllegalArgumentException e) {
            System.out.println("Error creating account: " + e.getMessage());
            return null;
        }
    }
    
    /**
     * Get account by account number
     */
    public Account getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }
    
    /**
     * Deposit money into an account - Demonstrates Polymorphism
     */
    public void deposit(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        try {
            account.deposit(amount); // Polymorphic call
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
    
    /**
     * Withdraw money from an account - Demonstrates Polymorphism
     */
    public void withdraw(String accountNumber, double amount) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        account.withdraw(amount); // Polymorphic call - different behavior for Savings vs Current
    }
    
    /**
     * Check balance of an account
     */
    public void checkBalance(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        System.out.println("\n========== Balance Inquiry ==========");
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Holder: " + account.getAccountHolderName());
        System.out.printf("Current Balance: ₹%.2f%n", account.getBalance());
        System.out.println("====================================\n");
    }
    
    /**
     * Display account information - Demonstrates Polymorphism
     */
    public void displayAccountInfo(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        // Polymorphic call - executes specific implementation based on actual object type
        account.displayAccountInfo();
        
        // Display specific details based on account type
        if (account instanceof SavingsAccount) {
            ((SavingsAccount) account).displaySavingsAccountDetails();
        } else if (account instanceof CurrentAccount) {
            ((CurrentAccount) account).displayCurrentAccountDetails();
        }
    }
    
    /**
     * Display transaction history
     */
    public void displayTransactionHistory(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        account.displayTransactionHistory();
    }
    
    /**
     * Apply monthly charges/interest to an account - Demonstrates Polymorphism
     */
    public void applyMonthlyCharges(String accountNumber) {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            System.out.println("Account not found!");
            return;
        }
        
        // Polymorphic call - different behavior for Savings vs Current
        account.applyMonthlyCharges();
    }
    
    /**
     * Apply monthly charges to all accounts
     */
    public void applyMonthlyChargesToAll() {
        System.out.println("\n========== Applying Monthly Charges/Interest to All Accounts ==========");
        for (Account account : accounts.values()) {
            System.out.println("\nProcessing: " + account.getAccountNumber() + " - " + account.getAccountHolderName());
            account.applyMonthlyCharges(); // Polymorphic call
        }
        System.out.println("\n======================================================================\n");
    }
    
    /**
     * Transfer money between accounts
     */
    public void transferFunds(String fromAccountNumber, String toAccountNumber, double amount) {
        Account fromAccount = accounts.get(fromAccountNumber);
        Account toAccount = accounts.get(toAccountNumber);
        
        if (fromAccount == null || toAccount == null) {
            System.out.println("One or both accounts not found!");
            return;
        }
        
        if (amount <= 0) {
            System.out.println("Transfer amount must be positive!");
            return;
        }
        
        System.out.println("\n========== Fund Transfer ==========");
        System.out.println("From: " + fromAccountNumber + " (" + fromAccount.getAccountHolderName() + ")");
        System.out.println("To: " + toAccountNumber + " (" + toAccount.getAccountHolderName() + ")");
        System.out.println("Amount: ₹" + amount);
        
        // Attempt withdrawal from source account
        if (fromAccount.withdraw(amount)) {
            // If successful, deposit to destination account
            try {
                toAccount.deposit(amount);
                System.out.println("\n✓ Transfer completed successfully!");
            } catch (Exception e) {
                // If deposit fails, refund the withdrawn amount
                fromAccount.deposit(amount);
                System.out.println("Transfer failed: " + e.getMessage());
            }
        } else {
            System.out.println("\nTransfer failed due to insufficient funds.");
        }
        System.out.println("===================================\n");
    }
    
    /**
     * List all accounts
     */
    public void listAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts in the system.");
            return;
        }
        
        System.out.println("\n========== All Bank Accounts ==========");
        for (Account account : accounts.values()) {
            System.out.printf("%-12s | %-20s | %-18s | Balance: ₹%-10.2f%n",
                            account.getAccountNumber(),
                            account.getAccountHolderName(),
                            account.getAccountType(),
                            account.getBalance());
        }
        System.out.println("=======================================\n");
    }
    
    /**
     * Get total number of accounts
     */
    public int getTotalAccounts() {
        return accounts.size();
    }
    
    /**
     * Check if account exists
     */
    public boolean accountExists(String accountNumber) {
        return accounts.containsKey(accountNumber);
    }
}
