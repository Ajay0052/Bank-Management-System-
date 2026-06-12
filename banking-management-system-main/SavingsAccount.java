public class SavingsAccount extends Account implements InterestBearing, Transferable {
    private double intersetRate;
    private static final double MINIMUM_BALANCE=500.0;

    public SavingsAccount(String accountNumber,String accountHolderName,double initialBalance){
        super(accountNumber, accountHolderName,initialBalance,"Saving Account");
        this.intersetRate= 0.04;   // 4% annual interest
    }

    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
        // TODO Auto-generated method stub
        if (amount <=0){
            System.out.println("Invalid withdrawal amount!");
            return;
        }
        if(balance - amount >= MINIMUM_BALANCE){
            balance-= amount;
            System.out.println("Withdraw: $"+ amount);
            System.out.println("New Balance:$"+ balance);
        }
        else{
            System.out.println("Cannot withdraw! Minimum balance of $"+MINIMUM_BALANCE+"must be maintained.");
        }
    }
        // Implementing InterestBearing Interface
    @Override
    public void applyInterest() {
        // TODO Auto-generated method stub
        double interest = balance * intersetRate;
        balance+= interest;
        System.out.println("Interst applied : $"+interest);
        System.out.println("New Balance:$"+balance); 
    }

    @Override
    public double getInterestRate() {
        // TODO Auto-generated method stub
        return intersetRate;
    }

    @Override
    public void setInterestRate(double rate) {
        // TODO Auto-generated method stub
        this.intersetRate=rate;
    }

    @Override
    public void transfer(Accountable targetAccount, double amount) throws InsufficientFundsException {
        // TODO Auto-generated method stub
        System.out.println("\n----Transfer Initiated------");
        if(balance - amount >= MINIMUM_BALANCE){
            this.withdraw(amount);
            targetAccount.deposit(amount);
            System.out.println("Transfer successful to account: "+ targetAccount.getAccountnumber());
        }
        else{
            System.out.println("Transfer failed! Minimum balance must be Maintained.");
            throw new InsufficientFundsException(amount);
        }
    }

    @Override
    public void displayAccountFeatures() {
        // TODO Auto-generated method stub
        System.out.println("Features:");
        System.out.println("- Interest Rate:"+(intersetRate*100)+"%");
        System.out.println("-Minimum Balance: $"+ MINIMUM_BALANCE);
        System.out.println("- Interest Bearing Account");
        System.out.println("- Transfer Enabled");
        System.out.println("===================\n");  
    }

    @Override
    public void displayAccountInfo() {
        // TODO Auto-generated method stub
        super.displayAccountInfo();
        System.out.println("Interest Rate: "+(intersetRate * 100)+"%" );
    }

    

    
}
