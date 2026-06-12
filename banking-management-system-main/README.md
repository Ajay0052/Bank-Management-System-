<<<<<<< HEAD
# Banking System - Complete OOP Project in Java

## 📋 Project Overview
This is a comprehensive Banking System implementation demonstrating all major Object-Oriented Programming (OOP) concepts in Java. The system manages customers, various account types, and banking operations with proper encapsulation, inheritance, polymorphism, and interface usage.

## 🎯 OOP Concepts Demonstrated

### 1. **Encapsulation**
- All classes use private fields with public getters/setters
- Data hiding and controlled access to class members
- Example: `Account` class with private `balance`, `accountNumber`

### 2. **Inheritance**
- Abstract `Account` class serves as parent
- Child classes: `SavingsAccount`, `CurrentAccount`, `FixedDepositAccount`
- Demonstrates IS-A relationship (SavingsAccount IS-A Account)

### 3. **Polymorphism**
- **Method Overriding**: Each account type overrides `withdraw()` and `displayAccountInfo()`
- **Runtime Polymorphism**: Different behavior based on actual object type
- Example: `Account[] accounts` can hold different account types

### 4. **Abstraction**
- Abstract `Account` class with abstract method `displayAccountFeatures()`
- Interfaces define contracts without implementation
- Hides complex implementation details

### 5. **Interfaces**
- **Accountable**: Basic account operations (deposit, withdraw, getBalance)
- **Transferable**: Money transfer capability between accounts
- **InterestBearing**: Interest calculation for savings/FD accounts
- Demonstrates multiple interface implementation

### 6. **Exception Handling**
- Custom `InsufficientFundsException` class
- Proper try-catch blocks throughout the code
- Business logic validation with exceptions

### 7. **Association & Composition**
- **Composition**: Customer HAS accounts (strong relationship)
- **Aggregation**: Bank manages customers and accounts
- **Association**: Relationships between classes

## 📁 Project Structure

```
banking-system/
├── Accountable.java              (Interface)
├── Transferable.java             (Interface)
├── InterestBearing.java          (Interface)
├── InsufficientFundsException.java (Custom Exception)
├── Account.java                  (Abstract Class)
├── SavingsAccount.java           (Concrete Class)
├── CurrentAccount.java           (Concrete Class)
├── FixedDepositAccount.java      (Concrete Class)
├── Customer.java                 (Class)
├── Bank.java                     (Class)
├── Transaction.java              (Class)
├── BankingSystem.java            (Main Class)
└── README.md                     (Documentation)
```

## 🏦 Features

### Account Types

1. **Savings Account**
   - Minimum balance requirement ($500)
   - Earns interest (4% annual)
   - Money transfer enabled
   - Cannot withdraw below minimum balance

2. **Current Account**
   - No minimum balance
   - Overdraft facility ($1000 limit)
   - Money transfer enabled
   - Suitable for business transactions

3. **Fixed Deposit Account**
   - Locked for maturity period
   - Higher interest rates (6-9% based on tenure)
   - Cannot withdraw before maturity
   - Monthly interest compounding

### Banking Operations

- ✅ Create customer accounts
- ✅ Open different account types
- ✅ Deposit money
- ✅ Withdraw money (with validation)
- ✅ Transfer between accounts
- ✅ Apply interest
- ✅ Display account information
- ✅ View customer portfolio

## 🚀 How to Compile and Run

### Step 1: Compile all Java files
```bash
javac *.java
```

### Step 2: Run the main program
```bash
java BankingSystem
```

## 💡 Code Highlights

### Polymorphism Example
```java
Account[] accounts = {savings, current, fixedDeposit};
for (Account account : accounts) {
    account.displayAccountInfo();  // Different behavior for each type
}
```

### Interface Implementation
```java
public class SavingsAccount extends Account 
    implements InterestBearing, Transferable {
    // Must implement all interface methods
}
```

### Exception Handling
```java
try {
    account.withdraw(5000);
} catch (InsufficientFundsException e) {
    System.out.println("Error: " + e.getMessage());
}
```

## 📊 Class Relationships

```
Accountable (Interface) ←──── Account (Abstract)
Transferable (Interface) ←──┬─ SavingsAccount
InterestBearing (Interface)←─┼─ CurrentAccount
                             └─ FixedDepositAccount

Customer (1) ──→ (Many) Account
Bank (1) ──→ (Many) Customer
Bank (1) ──→ (Many) Account
```

## 🎓 Learning Outcomes

After studying this project, you will understand:

1. ✅ How to design class hierarchies using inheritance
2. ✅ When and how to use abstract classes vs interfaces
3. ✅ Implementing multiple interfaces in a single class
4. ✅ Method overriding and runtime polymorphism
5. ✅ Proper encapsulation with access modifiers
6. ✅ Creating and handling custom exceptions
7. ✅ Association, composition, and aggregation relationships
8. ✅ Real-world application of OOP principles

## 🔧 Customization Ideas

Want to extend this project? Try adding:

- 📧 Email notifications for transactions
- 📜 Transaction history tracking
- 🔐 User authentication system
- 💳 Loan management system
- 📱 ATM withdrawal simulation
- 💰 Credit card accounts
- 📊 Account statement generation
- 🎯 Interest rate calculation variations

## 📝 Sample Output

When you run the program, you'll see:
- Customer creation
- Account opening for different types
- Deposit and withdrawal operations
- Interest calculations
- Money transfers
- Minimum balance validation
- Overdraft usage
- Fixed deposit maturity simulation
- Complete portfolio summaries

## 🎯 Best Practices Demonstrated

1. **Single Responsibility Principle**: Each class has one clear purpose
2. **Open/Closed Principle**: Open for extension, closed for modification
3. **Liskov Substitution**: Derived classes can substitute base class
4. **Interface Segregation**: Multiple small interfaces vs one large
5. **DRY (Don't Repeat Yourself)**: Common code in parent class
6. **Proper naming conventions**: Clear, descriptive names
7. **Comprehensive comments**: Every class and method documented

## 🤝 Contributing

This is a learning project. Feel free to:
- Add new account types
- Implement additional features
- Improve exception handling
- Add unit tests
- Create a GUI interface

## 📚 Further Reading

To deepen your understanding:
- Java OOP Documentation
- Design Patterns (Strategy, Factory, Singleton)
- SOLID Principles
- Clean Code principles

---

**Note**: This project is designed for educational purposes to demonstrate OOP concepts. It's not production-ready banking software and lacks security features required for real banking applications.

## ✨ Key Takeaway

This project demonstrates that OOP isn't just about syntax—it's about modeling real-world problems with proper abstraction, encapsulation, and relationships between entities. The banking domain naturally fits OOP principles, making it an excellent learning project.

---
 ADD
=======
# banking-management-system
OOPS-based Banking System in Java
>>>>>>> 3be45c5fc64d1064d66de0f6e691cc4937cf9f9b
