public class InsufficientFundsException extends Exception {
    private double amount;

    public InsufficientFundsException(double amount){
        super("Insufficient funds. Attempted to withdraw: $"+ amount);
        this.amount=amount;
    }

    public double getAmount(){
        return amount;
    }
}