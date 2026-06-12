import java.util.ArrayList;
import java.util.List;

public class Customer {
    private String customerId;
    private String name;
    private String email;
    private String phone;
    private List<Account> accounts;
    public Customer(String customerId, String name, String email, String phone) {
        this.customerId = customerId;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.accounts= new ArrayList<>();
    }

    public void addAccount(Account account){
        accounts.add(account);
        System.out.println("Account "+ account.getAccountnumber()+ " added to customer"+name);
    } 

    public List<Account> getAccounts(){
        return accounts;
    }

    public Account findAccount(String accountNumber){
        for (Account account: accounts){
            if (account.getAccountnumber().equals(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    public void displayAccountFeatures(){
        System.out.println("\n=============== Customer : "+ name + "========");
        System.out.println("Customer ID:"+ customerId);
        System.out.println("Email: "+ email);
        System.out.println("Phone: "+ phone);
        System.out.println("\n Accounts ("+ accounts.size()+"):");

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
        } else {
            for(Account account: accounts){
                account.displayAccountInfo();
            }
            
        }
    }

    public double getTotalBalance(){
        double total=0;
        for (Account account : accounts) {
            total+= account.getBalance();
        }
        return total;
    }


    public String getCustomerId(){
        return customerId;
    }

    public String getName(){
        return name;
    }

    public String getEmail(){
        return email;
    }

    public String getPhone(){
        return phone;
    }

    

    // Setters 

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void displayAllAccounts() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'displayAllAccounts'");
    }

    
    
}
