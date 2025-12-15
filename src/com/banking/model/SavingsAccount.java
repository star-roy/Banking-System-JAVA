package com.banking.model;

public class SavingsAccount extends Account {
    // Constants for savings account
    private static final double MINIMUM_BALANCE = 1000.0;
    private static final double INTEREST_RATE = 4.5; 
    private static final double WITHDRAWAL_LIMIT = 50000.0; 

    private int withdrawalCount; 
    private static final int FREE_WITHDRAWALS = 5;
    private static final double WITHDRAWAL_CHARGE = 10.0;
    
    public SavingsAccount(String accountNumber, String accountHolderName, double initialBalance) {
        super(accountNumber, accountHolderName, initialBalance);
        this.withdrawalCount = 0;
        
        if (initialBalance < MINIMUM_BALANCE) {
            throw new IllegalArgumentException(
                "Initial balance must be at least ₹" + MINIMUM_BALANCE + " for Savings Account");
        }
    }
    
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive!");
            return false;
        }
        
        if (amount > WITHDRAWAL_LIMIT) {
            System.out.println("Withdrawal limit exceeded! Maximum allowed: ₹" + WITHDRAWAL_LIMIT);
            return false;
        }
        
        double currentBalance = getBalance();
        double chargeAmount = 0;
 
        if (withdrawalCount >= FREE_WITHDRAWALS) {
            chargeAmount = WITHDRAWAL_CHARGE;
            System.out.println("Note: Withdrawal charge of ₹" + WITHDRAWAL_CHARGE + " will be applied.");
        }
        
        double totalDeduction = amount + chargeAmount;
        
        if (currentBalance - totalDeduction < MINIMUM_BALANCE) {
            System.out.println("Insufficient balance! Minimum balance of ₹" + MINIMUM_BALANCE + " must be maintained.");
            return false;
        }
   
        setBalance(currentBalance - totalDeduction);
        addTransaction("WITHDRAWAL", amount, "Cash Withdrawal");
        
        if (chargeAmount > 0) {
            addTransaction("CHARGES", chargeAmount, "Withdrawal Charge");
        }
        
        withdrawalCount++;
        System.out.println("Withdrawal successful! Amount: ₹" + amount);
        if (chargeAmount > 0) {
            System.out.println("Withdrawal charge: ₹" + chargeAmount);
        }
        System.out.printf("Remaining Balance: ₹%.2f%n", getBalance());
        return true;
    }
    
    @Override
    public void applyMonthlyCharges() {

        double currentBalance = getBalance();
        double monthlyInterest = (currentBalance * INTEREST_RATE) / (12 * 100);
        
        setBalance(currentBalance + monthlyInterest);
        addTransaction("INTEREST", monthlyInterest, "Monthly Interest Credit @ " + INTEREST_RATE + "% p.a.");
        
        System.out.printf("Monthly interest of ₹%.2f credited to account!%n", monthlyInterest);
       
        withdrawalCount = 0;
    }
    
    @Override
    public String getAccountType() {
        return "Savings Account";
    }
    
    public void displaySavingsAccountDetails() {
        displayAccountInfo();
        System.out.println("Interest Rate: " + INTEREST_RATE + "% per annum");
        System.out.println("Minimum Balance: ₹" + MINIMUM_BALANCE);
        System.out.println("Withdrawal Limit: ₹" + WITHDRAWAL_LIMIT);
        System.out.println("Free Withdrawals: " + FREE_WITHDRAWALS + " per month");
        System.out.println("Withdrawals this month: " + withdrawalCount);
    }
   
    public double getInterestRate() {
        return INTEREST_RATE;
    }
    
    public double getMinimumBalance() {
        return MINIMUM_BALANCE;
    }
    
    public int getWithdrawalCount() {
        return withdrawalCount;
    }
}
