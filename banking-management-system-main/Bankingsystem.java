
public class Bankingsystem {
    
    public static void main(String[] args) {
        // Create Bank
        Bank bank = new Bank("Global Trust Bank");
        bank.displayAccountSummary();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("           BANKING SYSTEM DEMONSTRATION");
        System.out.println("=".repeat(60));
        
        // ===== DEMO 1: Create Customers =====
        System.out.println("\n>>> DEMO 1: Creating Customers");
        System.out.println("-".repeat(60));
        Customer customer1 = bank.createCustomer("John Smith", "john@email.com", "555-0101");
        Customer customer2 = bank.createCustomer("Sarah Johnson", "sarah@email.com", "555-0102");
        
        // ===== DEMO 2: Create Different Account Types =====
        System.out.println("\n\n>>> DEMO 2: Creating Different Account Types");
        System.out.println("-".repeat(60));
        
        // Polymorphism: All stored as Account type
        Account savings1 = bank.createSavingsAccount(customer1.getCustomerId(), 2000);
        Account current1 = bank.createCurrentaccount(customer1.getCustomerId(), 5000);
        Account fd1 = bank.createFixeddepositaccount(customer1.getCustomerId(), 10000, 12);
        
        Account savings2 = bank.createSavingsAccount(customer2.getCustomerId(), 3000);
        
        // ===== DEMO 3: Display Account Information =====
        System.out.println("\n\n>>> DEMO 3: Displaying Account Details");
        System.out.println("-".repeat(60));
        savings1.displayAccountInfo();
        current1.displayAccountInfo();
        fd1.displayAccountInfo();
        
        // ===== DEMO 4: Basic Deposit and Withdrawal =====
        System.out.println("\n>>> DEMO 4: Deposit and Withdrawal Operations");
        System.out.println("-".repeat(60));
        System.out.println("\n[Depositing to Savings Account]");
        savings1.deposit(1000);
        
        System.out.println("\n[Withdrawing from Savings Account]");
        try {
            savings1.withdraw(500);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ===== DEMO 5: Demonstrating Minimum Balance Rule =====
        System.out.println("\n\n>>> DEMO 5: Testing Savings Account Minimum Balance");
        System.out.println("-".repeat(60));
        System.out.println("Current balance: $" + savings1.getBalance());
        System.out.println("Attempting to withdraw $2600 (would violate minimum balance)...");
        try {
            savings1.withdraw(2600);
        } catch (InsufficientFundsException e) {
            System.out.println("Withdrawal blocked: " + e.getMessage());
        }
        
        // ===== DEMO 6: Demonstrating Overdraft in Current Account =====
        System.out.println("\n\n>>> DEMO 6: Testing Current Account Overdraft");
        System.out.println("-".repeat(60));
        System.out.println("Current Account balance: $" + current1.getBalance());
        System.out.println("Overdraft limit: $" + ((CurrentAccount)current1).getOverdraftLimit());
        System.out.println("Withdrawing $5500 (using overdraft)...");
        try {
            current1.withdraw(5500);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ===== DEMO 7: Money Transfer Between Accounts =====
        System.out.println("\n\n>>> DEMO 7: Transfer Between Accounts");
        System.out.println("-".repeat(60));
        System.out.println("Transferring $500 from John's Savings to Sarah's Savings...");
        
        // Demonstrating interface usage - both implement Transferable
        if (savings1 instanceof Transferable) {
            try {
                ((Transferable) savings1).transfer(savings2, 500);
            } catch (InsufficientFundsException e) {
                System.out.println("Transfer failed: " + e.getMessage());
            }
        }
        
        System.out.println("\nBalances after transfer:");
        System.out.println("John's Savings: $" + savings1.getBalance());
        System.out.println("Sarah's Savings: $" + savings2.getBalance());
        
        // ===== DEMO 8: Interest Calculation =====
        System.out.println("\n\n>>> DEMO 8: Applying Interest to Savings Account");
        System.out.println("-".repeat(60));
        if (savings1 instanceof InterestBearing) {
            System.out.println("Balance before interest: $" + savings1.getBalance());
            ((InterestBearing) savings1).applyInterest();
        }
        
        // ===== DEMO 9: Fixed Deposit Maturity =====
        System.out.println("\n\n>>> DEMO 9: Fixed Deposit Account Maturity Demo");
        System.out.println("-".repeat(60));
        Fixeddepositaccount fdAccount = (Fixeddepositaccount) fd1;
        
        System.out.println("Attempting to withdraw before maturity...");
        try {
            fdAccount.withdraw(1000);
        } catch (InsufficientFundsException e) {
            System.out.println("Withdrawal blocked: Account not matured");
        }
        
        System.out.println("\nSimulating monthly interest application...");
        for (int i = 1; i <= 12; i++) {
            System.out.println("\n--- Month " + i + " ---");
            fdAccount.applyInterest();
        }
        
        System.out.println("\nNow attempting withdrawal after maturity...");
        try {
            fdAccount.withdraw(1000);
        } catch (InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // ===== DEMO 10: Customer Portfolio View =====
        System.out.println("\n\n>>> DEMO 10: Customer Portfolio Summary");
        System.out.println("-".repeat(60));
        customer1.displayAllAccounts();
        System.out.println("\nTotal Balance across all accounts: $" + customer1.getTotalBalance());
        
        // ===== DEMO 11: Polymorphism Demonstration =====
        System.out.println("\n\n>>> DEMO 11: Polymorphism - Treating All Accounts Uniformly");
        System.out.println("-".repeat(60));
        Account[] allAccounts = {savings1, current1, fd1, savings2};
        
        System.out.println("Displaying all accounts using polymorphism:");
        for (Account account : allAccounts) {
            System.out.println("\nAccount: " + account.getAccountnumber() + 
                             " | Type: " + account.getAccountType() + 
                             " | Balance: $" + account.getBalance());
            
            // Runtime polymorphism - calling overridden method
            account.displayAccountFeatures();
        }
        
        // ===== DEMO 12: Exception Handling =====
        System.out.println("\n>>> DEMO 12: Exception Handling Demonstration");
        System.out.println("-".repeat(60));
        System.out.println("Attempting invalid operations...");
        
        try {
            System.out.println("\n1. Attempting to withdraw more than balance:");
            savings2.withdraw(10000);
        } catch (InsufficientFundsException e) {
            System.out.println("Caught exception: " + e.getMessage());
            System.out.println("Attempted amount: $" + e.getAmount());
        }
        
        // ===== FINAL SUMMARY =====
        System.out.println("\n\n>>> FINAL BANK SUMMARY");
        System.out.println("-".repeat(60));
        bank.displayAccountSummary();
        
        System.out.println("\n" + "=".repeat(60));
        System.out.println("     DEMONSTRATION COMPLETE - ALL OOP CONCEPTS SHOWN");
        System.out.println("=".repeat(60));
        
        // Print OOP concepts covered
        printOOPConceptsSummary();
    }
    
    private static void printOOPConceptsSummary() {
        System.out.println("\n\n" + "=".repeat(60));
        System.out.println("           OOP CONCEPTS DEMONSTRATED");
        System.out.println("=".repeat(60));
        System.out.println("\n1. ENCAPSULATION:");
        System.out.println("   - Private fields in all classes");
        System.out.println("   - Public getters/setters for controlled access");
        
        System.out.println("\n2. INHERITANCE:");
        System.out.println("   - Account (abstract parent class)");
        System.out.println("   - SavingsAccount, CurrentAccount, FixedDepositAccount (children)");
        
        System.out.println("\n3. POLYMORPHISM:");
        System.out.println("   - Method overriding (withdraw, deposit methods)");
        System.out.println("   - Treating different account types through Account reference");
        System.out.println("   - Runtime polymorphism with displayAccountFeatures()");
        
        System.out.println("\n4. ABSTRACTION:");
        System.out.println("   - Abstract Account class with abstract method");
        System.out.println("   - Interface contracts (Accountable, Transferable, InterestBearing)");
        
        System.out.println("\n5. INTERFACES:");
        System.out.println("   - Accountable: Basic account operations");
        System.out.println("   - Transferable: Money transfer capability");
        System.out.println("   - InterestBearing: Interest calculation");
        
        System.out.println("\n6. EXCEPTION HANDLING:");
        System.out.println("   - Custom InsufficientFundsException");
        System.out.println("   - Try-catch blocks for error handling");
        
        System.out.println("\n7. ASSOCIATION & COMPOSITION:");
        System.out.println("   - Customer HAS multiple Accounts (composition)");
        System.out.println("   - Bank manages Customers and Accounts (aggregation)");
        
        System.out.println("\n" + "=".repeat(60) + "\n");
    }
}
