# Java Banking System

A console-based Banking System application built in Java, demonstrating core Object-Oriented Programming (OOP) principles including **Abstraction**, **Inheritance**, **Encapsulation**, and **Polymorphism**.

## 🎯 Project Overview

This project implements a fully functional banking system with support for multiple account types, transaction management, and interactive user operations. It's designed to showcase clean, reusable, and scalable code architecture suitable for a BTech CSE student portfolio.

## 🛠️ Tech Stack

- **Language**: Java (JDK 8 or higher)
- **Concepts**: Object-Oriented Programming (OOP)
- **Architecture**: Console-based application with menu-driven interface

## ✨ Features

### Account Types
1. **Savings Account**
   - Minimum balance requirement: ₹1,000
   - Interest rate: 4.5% per annum
   - 5 free withdrawals per month
   - Withdrawal limit: ₹50,000 per transaction
   - Additional charges after free withdrawal limit

2. **Current Account**
   - Minimum balance requirement: ₹5,000
   - Overdraft facility: Up to ₹50,000
   - Monthly maintenance fee: ₹100
   - Overdraft interest: 12% per annum
   - No withdrawal limits

### Banking Operations
- ✅ Create new accounts (Savings/Current)
- ✅ Deposit money
- ✅ Withdraw money (with account-specific rules)
- ✅ Check account balance
- ✅ View detailed account information
- ✅ View complete transaction history
- ✅ Transfer funds between accounts
- ✅ Apply monthly charges/interest
- ✅ List all accounts in the system

## 🏗️ Project Structure

```
Banking System/
│
├── src/
│   └── com/
│       └── banking/
│           ├── BankingApp.java              # Main application with menu
│           ├── model/
│           │   ├── Account.java             # Abstract base class
│           │   ├── SavingsAccount.java      # Savings account implementation
│           │   ├── CurrentAccount.java      # Current account implementation
│           │   ├── Customer.java            # Customer information
│           │   └── Transaction.java         # Transaction records
│           └── service/
│               └── BankingSystem.java       # Banking system manager
│
└── README.md
```

## 🎓 OOP Concepts Demonstrated

### 1. **Abstraction**
- `Account` is an abstract class that defines the contract for all account types
- Abstract methods like `withdraw()`, `applyMonthlyCharges()`, and `getAccountType()` must be implemented by subclasses
- Hides implementation details while exposing only necessary operations

### 2. **Inheritance**
- `SavingsAccount` and `CurrentAccount` extend the `Account` base class
- Inherit common properties (accountNumber, balance, accountHolderName)
- Inherit common methods (deposit, displayAccountInfo, transaction history)
- Promotes code reusability and establishes "IS-A" relationships

### 3. **Encapsulation**
- Private fields with public getter methods for controlled access
- Protected setters accessible only to subclasses
- Data hiding ensures security and integrity
- Validation logic encapsulated within methods

### 4. **Polymorphism**
- **Method Overriding**: `withdraw()`, `applyMonthlyCharges()` behave differently in Savings vs Current accounts
- **Runtime Polymorphism**: Same method call produces different results based on object type
- **Collection of parent type**: `Map<String, Account>` can hold both SavingsAccount and CurrentAccount objects
- Enables flexible and extensible code design

## 🚀 How to Run

### Prerequisites
- Java Development Kit (JDK) 8 or higher installed
- Command line terminal or IDE (Eclipse, IntelliJ IDEA, VS Code)

### Using Command Line

1. **Navigate to the project directory**
   ```bash
   cd "d:\VISUALSTD\Banking System"
   ```

2. **Compile the Java files**
   ```bash
   javac -d bin src/com/banking/*.java src/com/banking/model/*.java src/com/banking/service/*.java
   ```

3. **Run the application**
   ```bash
   java -cp bin com.banking.BankingApp
   ```

### Using IDE
1. Open the project in your IDE
2. Locate `BankingApp.java`
3. Right-click and select "Run as Java Application"

## 📖 Usage Example

```
╔═══════════════════════════════════════════════════════╗
║     WELCOME TO JAVA BANKING SYSTEM                    ║
║     Console-Based Banking Application                 ║
╚═══════════════════════════════════════════════════════╝

╔═══════════════════════════════════════════════════════╗
║              MAIN MENU                                ║
╠═══════════════════════════════════════════════════════╣
║  1. Create New Account                                ║
║  2. Deposit Money                                     ║
║  3. Withdraw Money                                    ║
║  4. Check Balance                                     ║
║  5. View Account Details                              ║
║  6. View Transaction History                          ║
║  7. Transfer Funds                                    ║
║  8. Apply Monthly Charges/Interest                    ║
║  9. List All Accounts                                 ║
║  0. Exit                                              ║
╚═══════════════════════════════════════════════════════╝
```

## 💡 Key Highlights for CV

- **Clean Code Architecture**: Well-organized package structure and separation of concerns
- **Design Patterns**: Repository pattern for account management
- **Error Handling**: Comprehensive input validation and exception handling
- **Real-world Application**: Implements actual banking business rules
- **Scalability**: Easy to extend with new account types or features
- **Documentation**: Well-commented code with clear explanations

## 📝 Sample Operations

### Creating a Savings Account
```
Enter account holder name: John Doe
Enter initial deposit amount: ₹5000

✓ Savings Account created successfully!
Account Number: ACC1001
Account Holder: John Doe
Initial Balance: ₹5000.00
```

### Withdrawal with Account-Specific Rules
- **Savings Account**: Checks minimum balance, withdrawal limits, and free withdrawal quota
- **Current Account**: Allows overdraft facility if balance insufficient

### Transaction History
```
========== Transaction History ==========
Account: ACC1001 (John Doe)
-----------------------------------------
[15-12-2025 10:30:45] DEPOSIT      ₹5000.00   - Initial Deposit
[15-12-2025 10:35:22] WITHDRAWAL   ₹2000.00   - Cash Withdrawal
[15-12-2025 10:40:10] DEPOSIT      ₹3000.00   - Cash Deposit
[15-12-2025 11:00:00] INTEREST     ₹30.00     - Monthly Interest Credit @ 4.5% p.a.
=========================================
```

## 🔍 Code Quality Features

- ✅ Single Responsibility Principle
- ✅ DRY (Don't Repeat Yourself)
- ✅ Meaningful variable and method names
- ✅ Consistent code formatting
- ✅ Input validation and error messages
- ✅ Type safety and encapsulation

## 🎯 Learning Outcomes

This project demonstrates:
- Strong understanding of OOP principles in Java
- Ability to design and implement class hierarchies
- Knowledge of abstraction and interface design
- Experience with collection frameworks (HashMap, ArrayList)
- Console-based user interaction handling
- Business logic implementation
- Code organization and project structure

## 📧 Contact

**[Your Name]**
- BTech CSE Student
- Final Year
- [Your Email]
- [Your LinkedIn]

## 📄 License

This project is created for educational purposes as part of BTech CSE curriculum.

---

**Note**: This project showcases intermediate-level Java programming skills with emphasis on Object-Oriented Design, making it perfect for inclusion in a student portfolio or CV.
