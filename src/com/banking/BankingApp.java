package com.banking;

import com.banking.model.*;
import com.banking.service.BankingSystem;
import java.util.Scanner;

public class BankingApp {
    private static BankingSystem bankingSystem = new BankingSystem();
    private static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║     WELCOME TO JAVA BANKING SYSTEM                    ║");
        System.out.println("║     Console-Based Banking Application                 ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝\n");
        
        boolean running = true;
        
        while (running) {
            displayMainMenu();
            int choice = getIntInput("Enter your choice: ");
            
            switch (choice) {
                case 1:
                    createAccountMenu();
                    break;
                case 2:
                    depositMoney();
                    break;
                case 3:
                    withdrawMoney();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    viewAccountDetails();
                    break;
                case 6:
                    viewTransactionHistory();
                    break;
                case 7:
                    transferFunds();
                    break;
                case 8:
                    applyMonthlyCharges();
                    break;
                case 9:
                    listAllAccounts();
                    break;
                case 0:
                    System.out.println("\n╔═══════════════════════════════════════════════════════╗");
                    System.out.println("║  Thank you for using Java Banking System!            ║");
                    System.out.println("║  Have a great day!                                    ║");
                    System.out.println("╚═══════════════════════════════════════════════════════╝\n");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice! Please try again.");
            }
            
            if (running) {
                System.out.println("\nPress Enter to continue...");
                scanner.nextLine();
            }
        }
        
        scanner.close();
    }
    
    private static void displayMainMenu() {
        System.out.println("\n╔═══════════════════════════════════════════════════════╗");
        System.out.println("║              MAIN MENU                                ║");
        System.out.println("╠═══════════════════════════════════════════════════════╣");
        System.out.println("║  1. Create New Account                                ║");
        System.out.println("║  2. Deposit Money                                     ║");
        System.out.println("║  3. Withdraw Money                                    ║");
        System.out.println("║  4. Check Balance                                     ║");
        System.out.println("║  5. View Account Details                              ║");
        System.out.println("║  6. View Transaction History                          ║");
        System.out.println("║  7. Transfer Funds                                    ║");
        System.out.println("║  8. Apply Monthly Charges/Interest                    ║");
        System.out.println("║  9. List All Accounts                                 ║");
        System.out.println("║  0. Exit                                              ║");
        System.out.println("╚═══════════════════════════════════════════════════════╝");
    }
    
    private static void createAccountMenu() {
        System.out.println("\n========== Create New Account ==========");
        System.out.println("1. Savings Account");
        System.out.println("2. Current Account");
        System.out.println("========================================");
        
        int accountType = getIntInput("Select account type: ");
        
        scanner.nextLine();
        System.out.print("Enter account holder name: ");
        String name = scanner.nextLine();
        
        double initialBalance = getDoubleInput("Enter initial deposit amount: ₹");
        
        Account account = null;
        if (accountType == 1) {
            System.out.println("\n--- Savings Account Requirements ---");
            System.out.println("• Minimum Balance: ₹1000");
            System.out.println("• Interest Rate: 4.5% per annum");
            System.out.println("• Free Withdrawals: 5 per month");
            System.out.println("• Withdrawal Limit: ₹50,000");
            account = bankingSystem.createSavingsAccount(name, initialBalance);
        } else if (accountType == 2) {
            System.out.println("\n--- Current Account Requirements ---");
            System.out.println("• Minimum Balance: ₹5000");
            System.out.println("• Overdraft Limit: ₹50,000");
            System.out.println("• Monthly Maintenance Fee: ₹100");
            account = bankingSystem.createCurrentAccount(name, initialBalance);
        } else {
            System.out.println("Invalid account type!");
        }
        
        if (account != null) {
            System.out.println("\n✓ Please note your Account Number for future transactions.");
        }
    }
    
    private static void depositMoney() {
        System.out.println("\n========== Deposit Money ==========");
        scanner.nextLine();
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        if (!bankingSystem.accountExists(accountNumber)) {
            System.out.println("Account not found!");
            return;
        }
        
        double amount = getDoubleInput("Enter deposit amount: ₹");
        bankingSystem.deposit(accountNumber, amount);
    }
    
    private static void withdrawMoney() {
        System.out.println("\n========== Withdraw Money ==========");
        scanner.nextLine();
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        if (!bankingSystem.accountExists(accountNumber)) {
            System.out.println("Account not found!");
            return;
        }
        
        double amount = getDoubleInput("Enter withdrawal amount: ₹");
        bankingSystem.withdraw(accountNumber, amount);
    }
    
    private static void checkBalance() {
        System.out.println("\n========== Balance Inquiry ==========");
        scanner.nextLine();
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        bankingSystem.checkBalance(accountNumber);
    }
    
    private static void viewAccountDetails() {
        System.out.println("\n========== Account Details ==========");
        scanner.nextLine();
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        bankingSystem.displayAccountInfo(accountNumber);
    }
    
    private static void viewTransactionHistory() {
        System.out.println("\n========== Transaction History ==========");
        scanner.nextLine();
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();
        
        bankingSystem.displayTransactionHistory(accountNumber);
    }
    
    private static void transferFunds() {
        System.out.println("\n========== Transfer Funds ==========");
        scanner.nextLine();
        System.out.print("Enter source account number: ");
        String fromAccount = scanner.nextLine();
        
        if (!bankingSystem.accountExists(fromAccount)) {
            System.out.println("Source account not found!");
            return;
        }
        
        System.out.print("Enter destination account number: ");
        String toAccount = scanner.nextLine();
        
        if (!bankingSystem.accountExists(toAccount)) {
            System.out.println("Destination account not found!");
            return;
        }
        
        double amount = getDoubleInput("Enter transfer amount: ₹");
        bankingSystem.transferFunds(fromAccount, toAccount, amount);
    }
    
    private static void applyMonthlyCharges() {
        System.out.println("\n========== Monthly Charges/Interest ==========");
        System.out.println("1. Apply to specific account");
        System.out.println("2. Apply to all accounts");
        
        int choice = getIntInput("Enter your choice: ");
        
        if (choice == 1) {
            scanner.nextLine();
            System.out.print("Enter account number: ");
            String accountNumber = scanner.nextLine();
            bankingSystem.applyMonthlyCharges(accountNumber);
        } else if (choice == 2) {
            bankingSystem.applyMonthlyChargesToAll();
        } else {
            System.out.println("Invalid choice!");
        }
    }
    
    private static void listAllAccounts() {
        bankingSystem.listAllAccounts();
    }
    
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a number.");
                scanner.nextLine();
            }
        }
    }
    
    private static double getDoubleInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return scanner.nextDouble();
            } catch (Exception e) {
                System.out.println("Invalid input! Please enter a valid amount.");
                scanner.nextLine();
            }
        }
    }
}
