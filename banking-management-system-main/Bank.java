import java.util.HashMap;
import java.util.Map;


public class Bank {
    private String bankName;
    private Map<String, Customer> customers;
    private Map<String, Account> accounts;
    private int customerIdCounter;
    private int accountIdCounter;

    public Bank(String bankName){
        this.bankName=bankName;
        this.customers = new HashMap<>();
        this.accounts = new HashMap<>();
        this.customerIdCounter= 1000;
        this.accountIdCounter=10000;
    }
        // Create Saving Account
    public Customer createCustomer(String name, String email,String phone){
        String customerId = "CUST" +(customerIdCounter++);
        Customer customer = new Customer(customerId, name, email, phone);
        customers.put(customerId, customer);
        System.out.println("\n*** Customer Created Successfully! ***");
        System.out.println("Customer ID: "+ customerId);
        System.out.println("Name: "+ name);
        return customer;
    }

    // Create Saving Account
    public SavingsAccount createSavingsAccount(String customerId , double initialDeposit){
        Customer customer = customers.get(customerId);
        if (customer == null) {
            System.out.println(" Customer not found! ");
            return null;
        }

        String accountNumber = "SA" +(accountIdCounter++);
        SavingsAccount account = new SavingsAccount(accountNumber, customer.getName(), initialDeposit);

        customer.addAccount(account);
        accounts.put(accountNumber, account);

        System.out.println("Saving Account created: "+ accountNumber);
        return account;
    }

    // Create Current Account
    public CurrentAccount createCurrentaccount(String customerId, double initialDeposit) {
    Customer customer = customers.get(customerId);
    if (customer == null) {
        System.out.println("Coustomer not found!");
        return null;
    }

    String accountNumber= "CA"+(accountIdCounter++);
    CurrentAccount account = new CurrentAccount(accountNumber, customer.getName(), initialDeposit);

    customer.addAccount(account);
    accounts.put(accountNumber, account);

    System.out.println("Customer Account created: "+ accountNumber);
    return account;
    }

    // Create Fixed Deposit Account

    public Fixeddepositaccount createFixeddepositaccount(String customerId, double depositAmount, int months) {
        Customer customer = customers.get(customerId);
        if (customer == null) {
            System.out.println("Customer not found!");
            return null;
        }
        
        String accountNumber = "FD" + (accountIdCounter++);
        Fixeddepositaccount account = new Fixeddepositaccount(accountNumber, customer.getName(), depositAmount, months);
        
        customer.addAccount(account);
        accounts.put(accountNumber, account);
        
        System.out.println("Fixed Deposit Account created: " + accountNumber);
        return account;
    }

    // Get customer
    public Customer getCustomer(String customerId){
        return customers.get(customerId);
    }

    // Get account
    public Account getAccount(String accountNumber){
            return accounts.get(accountNumber);
    }

    // Display bank summary

    public void displayAccountSummary(){
         System.out.println("\n" + "=".repeat(50));
        System.out.println("           " + bankName.toUpperCase());
        System.out.println("=".repeat(50));
        System.out.println("Total Customers: " + customers.size());
        System.out.println("Total Accounts: " + accounts.size());
        
        double totalDeposits = 0;
        for (Account account : accounts.values()) {
            totalDeposits += account.getBalance();
        }
        System.out.println("Total Deposits: $" + totalDeposits);
        System.out.println("=".repeat(50) + "\n");
    }
    
    public String getBankName() {
        return bankName;
    }

}
