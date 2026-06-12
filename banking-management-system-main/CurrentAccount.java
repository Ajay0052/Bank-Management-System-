public class CurrentAccount extends Account implements Transferable {
    private double overdraftLimit;
    private static final double DEFAULT_OVERDRAFT_LIMIT = 1000.0;

    // Constructor with default overdraft
    public CurrentAccount(String accountNumber, String accountHolderName, double initialBalance) {
        super(accountNumber, accountHolderName, initialBalance, "Current Account");
        this.overdraftLimit = DEFAULT_OVERDRAFT_LIMIT;
    }

    // Constructor with custom overdraft
    public CurrentAccount(String accountNumber, String accountHolderName, double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolderName, initialBalance, "Current Account");
        this.overdraftLimit = overdraftLimit;
    }

    // OVERRIDE withdraw() to allow overdraft
    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        if (amount <= 0) {
            System.out.println("Invalid withdrawal amount!");
            return;
        }
        
        // Check if withdrawal is within overdraft limit
        if (balance + overdraftLimit >= amount) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
            System.out.println("New Balance: $" + balance);
            
            // Warning if account goes negative
            if (balance < 0) {
                System.out.println("Warning: Account is in overdraft!");
            }
        } else {
            System.out.println("Withdrawal exceeds overdraft limit!");
            throw new InsufficientFundsException(amount);
        }
    }

    // IMPLEMENT transfer() from Transferable interface
    @Override
    public void transfer(Accountable targetAccount, double amount) throws InsufficientFundsException {
        System.out.println("\n--- Transfer Initiated ---");
        
        if (balance + overdraftLimit >= amount) {
            this.withdraw(amount);  // Use withdraw() method
            targetAccount.deposit(amount);  // Deposit to target
            System.out.println("Transfer successful to account: " + targetAccount.getAccountnumber());
        } else {
            System.out.println("Transfer failed! Exceeds overdraft limit.");
            throw new InsufficientFundsException(amount);
        }
    }

    // Getters and Setters
    public double getOverdraftLimit() {
        return overdraftLimit;
    }

    public void setOverdraftLimit(double overdraftLimit) {
        this.overdraftLimit = overdraftLimit;
    }

    public double getAvailableBalance() {
        return balance + overdraftLimit;
    }

    // Display methods
    @Override
    public void displayAccountFeatures() {
        System.out.println("Features:");
        System.out.println("- Overdraft Limit: $" + overdraftLimit);
        System.out.println("- Available Balance: $" + getAvailableBalance());
        System.out.println("- No Minimum Balance");
        System.out.println("- Transfer Enabled");
        System.out.println("=========================================\n");
    }

    @Override
    public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Overdraft Limit: $" + overdraftLimit);
        System.out.println("Available Balance: $" + getAvailableBalance());
        displayAccountFeatures();
    }
}