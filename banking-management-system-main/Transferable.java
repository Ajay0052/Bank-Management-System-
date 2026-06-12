public interface Transferable {
    void transfer(Accountable targetAccount, double amount) throws InsufficientFundsException;
}
