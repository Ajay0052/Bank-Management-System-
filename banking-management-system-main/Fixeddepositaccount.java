public class Fixeddepositaccount extends Account implements InterestBearing{
    private double interestRate;
    private int maturityMonths;
    private int monthsPassed;
    private boolean isMatured;
    public Fixeddepositaccount(String accountNumber, String accountHolderName, double initialDeposit,int maturityMonths) {
        super(accountNumber, accountHolderName, initialDeposit, "Fixed Deposit Account");
        this.maturityMonths = maturityMonths;
        this.monthsPassed = 0;
        this.isMatured = false;


        // Interest rate based on maturity period
        if (maturityMonths <=6) {
            this.interestRate=0.06;//6%
        }
        else if (maturityMonths<=12) {
            this.interestRate=0.075; //7.5%
        }
        else{
            this.interestRate= 0.09; // 9%
        }
    }

     //override deposit - can only deposit during creation
    @Override
    public void deposit(double amount) {
        System.out.println("Cannot deposit to fixed Deposit account after creation");
        
    }
   
    @Override
    public void withdraw(double amount) throws InsufficientFundsException {
            if (!isMatured) {
                System.out.println("Cannot Withdraw! Account has not matured yet.");
                System.out.println("Months remaining: "+ (maturityMonths-monthsPassed));
                throw new InsufficientFundsException(amount);
            }
        super.withdraw(amount);
    }

    //Implementing Interestbearing interface
    @Override
    public void applyInterest() {
        monthsPassed++;
        if (monthsPassed >= maturityMonths) {
                isMatured=true;    
         }
        double monthlyRate = interestRate / 12;
        double interest =balance * monthlyRate;
        balance +=interest;
        System.out.println("month "+ monthsPassed+ "interest applied : $"+ interest);
        System.out.println("Current Balance: $"+ balance);

        if (isMatured) {
            System.out.println("*** Account has MATURED! You can Now withdraw.***");
        }
    }


    @Override
    public double getInterestRate() {
        return interestRate;
    }

    @Override
    public void setInterestRate(double rate) {
        System.out.println("Cannot change interest rate for Fixed Deposit!");
    }

    public boolean isMatured(){
        return isMatured;
    }

    public int getMaturityMonths(){
        return maturityMonths;
    }

    public int getMonthsPassed(){
        return monthsPassed;
    }

     @Override
    public void displayAccountFeatures() {
        System.out.println("Features");
        System.out.println("- Interest Rate : "+(interestRate * 100)+ "%");
        System.out.println("- Maturity Period:"+maturityMonths+ "months");
        System.out.println("- Months Passed: "+ monthsPassed);
        System.out.println("Status: "+(isMatured ? "MATURED" : "LOCKED"));
        System.out.println("- No withdrawals until maturity");
        System.out.println("===========================================");
    }

     @Override
     public void displayAccountInfo() {
        super.displayAccountInfo();
        System.out.println("Interest Rate"+ (interestRate * 100)+"%");
        System.out.println("Maturity Period: "+ maturityMonths + "months");
        System.out.println("Status: "+(isMatured ? "MATURED" : "LOCKED"));
        displayAccountFeatures();;
    }   
}
