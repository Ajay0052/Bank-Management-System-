import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;;

public class Transaction {
    private final String transactionId;
    private final String accountNumber;
    private final String transactionType;
    private final double amount;
    private final LocalDateTime timestamp;
    private final String description;

    public Transaction(String transactionId, String accountNumber, String transactionType,double amount, String description) {
        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.timestamp = LocalDateTime.now();
        this.description = description;
    }
    
    public void displayTransaction() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        System.out.println("\n--- Transaction Details ---");
        System.out.println("Transaction ID: " + transactionId);
        System.out.println("Account: " + accountNumber);
        System.out.println("Type: " + transactionType);
        System.out.println("Amount: $" + amount);
        System.out.println("Time: " + timestamp.format(formatter));
        System.out.println("Description: " + description);
    }
    
    // Only getters - demonstrating immutability
    public String getTransactionId() {
        return transactionId;
    }
    
    public String getAccountNumber() {
        return accountNumber;
    }
    
    public String getTransactionType() {
        return transactionType;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    
    public String getDescription() {
        return description;
    }
}
