public class SavingsAccount extends Account {
    private final double minimumBalance;
    private final double interestRate; // percent, e.g. 4 means 4%

    public SavingsAccount(String accountNumber, String holderName, double openingBalance,
                          double minimumBalance, double interestRate) {
        super(accountNumber, holderName, openingBalance);
        if (minimumBalance < 0 || interestRate < 0) {
            throw new IllegalArgumentException("Minimum balance and interest rate cannot be negative.");
        }
        if (openingBalance < minimumBalance) {
            throw new IllegalArgumentException(
                    "Opening balance must be at least the minimum balance (" + minimumBalance + ").");
        }
        this.minimumBalance = minimumBalance;
        this.interestRate = interestRate;
    }

    public double getMinimumBalance() { return minimumBalance; }

    public double getInterestRate() { return interestRate; }

    @Override
    protected boolean canWithdraw(double amount) {
        return getBalance() - amount >= minimumBalance;
    }

    @Override
    protected String getAccountType() {
        return "Savings";
    }

    
    public double addInterest() {
        double interest = getBalance() * interestRate / 100.0;
        if (interest > 0) {
            deposit(interest, "INTEREST");
        }
        return interest;
    }
}