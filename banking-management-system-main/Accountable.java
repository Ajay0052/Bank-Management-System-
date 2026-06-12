public interface Accountable {

    void deposit(double amount);
    void withdraw(double amount) throws InsufficientFundsException;
    double getBalance();
    String getAccountnumber();
    void displayAccountInfo();
}
