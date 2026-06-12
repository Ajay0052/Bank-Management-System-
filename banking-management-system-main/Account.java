public abstract class Account implements Accountable{
    // Encapsulation: Private fields
    private String accountNumber;
    private String accountHolderName;
    protected double balance;
    private String accountType;

    // Constructor
    public Account(String accountNumber, String accountHolderName,double initialBalance,String accountType){
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = initialBalance;
        this.accountType = accountType;
    }

    // Implementing Accountable interface methods

    public void deposit(double amount){
        if(amount > 0){
            balance+=amount;
            System.out.println("Deposited: $"+ amount);
            System.out.println("New Balance: $"+ balance);
        }
        else{
            System.out.println("Invalid deposit amount"); 
        }
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        if(amount <=0){
           System.out.println("invalid withdrawal amount");
           return;
        }
        if (balance>=amount){
            balance-=amount;
            System.out.println("Withdrawn: $"+ amount);
            System.out.println("New Balance: $"+ balance);
        }
        else{
            throw new InsufficientFundsException(amount);
        }
    }

    public double getBalance(){
        return balance;
    }

    
    public String getAccountnumber(){
        return accountNumber;
    }
    // Getters demonstrating encapsulation
    public String  getAccountHolderName(){
        return accountHolderName;
    }

    public String getAccountType(){
        return accountType;
    }

    // Template method pattern - can be overridden by subclasses
    
    public void displayAccountInfo(){
        System.out.println("\n====== Account Information=======");
        System.out.println("Account Type: "+ accountType);
        System.out.println("Account Number: "+ accountNumber);
        System.out.println("Account Number: "+ accountNumber);
        System.out.println("Account Holder: "+ accountHolderName);
        System.out.println("Balance: $"+ balance);
    }

    // Abstract method - must be implemented by subclasses
    public abstract void displayAccountFeatures();

    public double getInterestRate() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getInterestRate'");
    }

    public void applyInterest() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'applyInterest'");
    }

}