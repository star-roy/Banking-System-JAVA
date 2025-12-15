package com.banking.model;

public class CurrentAccount extends Account {
    // Constants for current account
    private static final double MINIMUM_BALANCE = 5000.0;
    private static final double OVERDRAFT_LIMIT = 50000.0;
    private static final double OVERDRAFT_INTEREST_RATE = 12.0;
    private static final double MONTHLY_MAINTENANCE_FEE = 100.0;
    
    private double overdraftUsed;
    
    public CurrentAccount(String accountNumber, String accountHolderName, double initialBalance) {
        super(accountNumber, accountHolderName, initialBalance);
        this.overdraftUsed = 0.0;
        
        if (initialBalance < MINIMUM_BALANCE) {
            throw new IllegalArgumentException(
                "Initial balance must be at least ₹" + MINIMUM_BALANCE + " for Current Account");
        }
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return false;
        }
        
        double currentBalance = getBalance();
        double availableBalance = currentBalance + (OVERDRAFT_LIMIT - overdraftUsed);
        
        if (amount > availableBalance) {
            System.out.println("Insufficient funds! Available balance (including overdraft): ₹" + availableBalance);
            return false;
        }
        
        // Process withdrawal
        if (amount <= currentBalance) {
            setBalance(currentBalance - amount);
            addTransaction("WITHDRAWAL", amount, "Cash Withdrawal");
            System.out.println("Withdrawal successful! Amount: ₹" + amount);
        } else {
            double overdraftNeeded = amount - currentBalance;
            setBalance(0);
            overdraftUsed += overdraftNeeded;
            addTransaction("WITHDRAWAL", amount, "Cash Withdrawal (Overdraft used: ₹" + overdraftNeeded + ")");
            System.out.println("Withdrawal successful! Amount: ₹" + amount);
            System.out.println("Overdraft used: ₹" + overdraftNeeded);
            System.out.println("Total overdraft: ₹" + overdraftUsed);
        }
        
        System.out.printf("Remaining Balance: ₹%.2f%n", getBalance());
        if (overdraftUsed > 0) {
            System.out.printf("Overdraft Outstanding: ₹%.2f%n", overdraftUsed);
        }
        return true;
    }

    @Override
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }
        
        if (overdraftUsed > 0) {
            if (amount >= overdraftUsed) {
                double remainingAmount = amount - overdraftUsed;
                System.out.printf("Overdraft of ₹%.2f repaid.%n", overdraftUsed);
                overdraftUsed = 0;
                
                double currentBalance = getBalance();
                setBalance(currentBalance + remainingAmount);
                addTransaction("DEPOSIT", amount, "Cash Deposit (Overdraft Repaid)");
            } else {
                overdraftUsed -= amount;
                addTransaction("DEPOSIT", amount, "Cash Deposit (Partial Overdraft Repayment)");
                System.out.printf("Partial overdraft repayment. Remaining overdraft: ₹%.2f%n", overdraftUsed);
            }
        } else {
            double currentBalance = getBalance();
            setBalance(currentBalance + amount);
            addTransaction("DEPOSIT", amount, "Cash Deposit");
        }
        
        System.out.println("Deposit successful! Amount: ₹" + amount);
        System.out.printf("Current Balance: ₹%.2f%n", getBalance());
    }
    
    @Override
    public void applyMonthlyCharges() {
        double totalCharges = MONTHLY_MAINTENANCE_FEE;

        double overdraftInterest = 0;
        if (overdraftUsed > 0) {
            overdraftInterest = (overdraftUsed * OVERDRAFT_INTEREST_RATE) / (12 * 100);
            totalCharges += overdraftInterest;
        }
        
        double currentBalance = getBalance();
        setBalance(currentBalance - totalCharges);
        
        addTransaction("CHARGES", totalCharges, 
                      "Monthly Charges (Maintenance: ₹" + MONTHLY_MAINTENANCE_FEE + 
                      (overdraftInterest > 0 ? ", Overdraft Interest: ₹" + String.format("%.2f", overdraftInterest) : "") + ")");
        
        System.out.printf("Monthly charges of ₹%.2f deducted from account!%n", totalCharges);
        if (overdraftInterest > 0) {
            System.out.printf("(Includes overdraft interest: ₹%.2f)%n", overdraftInterest);
        }
    }
    
    @Override
    public String getAccountType() {
        return "Current Account";
    }
    
    // Additional method specific to Current Account
    public void displayCurrentAccountDetails() {
        displayAccountInfo();
        System.out.println("Minimum Balance: ₹" + MINIMUM_BALANCE);
        System.out.println("Overdraft Limit: ₹" + OVERDRAFT_LIMIT);
        System.out.println("Overdraft Used: ₹" + overdraftUsed);
        System.out.println("Available Overdraft: ₹" + (OVERDRAFT_LIMIT - overdraftUsed));
        System.out.println("Monthly Maintenance Fee: ₹" + MONTHLY_MAINTENANCE_FEE);
        if (overdraftUsed > 0) {
            System.out.println("Overdraft Interest Rate: " + OVERDRAFT_INTEREST_RATE + "% per annum");
        }
    }
    
    public double getOverdraftLimit() {
        return OVERDRAFT_LIMIT;
    }
    
    public double getOverdraftUsed() {
        return overdraftUsed;
    }
    
    public double getAvailableOverdraft() {
        return OVERDRAFT_LIMIT - overdraftUsed;
    }
    
    public double getMinimumBalance() {
        return MINIMUM_BALANCE;
    }
}
