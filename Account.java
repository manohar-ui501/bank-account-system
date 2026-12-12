import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


public abstract class Account {
    private final String accountNumber;
    private final String holderName;
    private double balance;
    private final List<Transaction> history = new ArrayList<>();

    protected Account(String accountNumber, String holderName, double openingBalance) {
        if (accountNumber == null || accountNumber.trim().isEmpty()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (holderName == null || holderName.trim().isEmpty()) {
            throw new IllegalArgumentException("Holder name cannot be empty.");
        }
        if (Double.isNaN(openingBalance) || openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber.trim();
        this.holderName = holderName.trim();
        this.balance = openingBalance;
        record("OPEN", openingBalance);
    }

    
    protected abstract boolean canWithdraw(double amount);

    
    protected abstract String getAccountType();

    public String getAccountNumber() { return accountNumber; }

    public String getHolderName() { return holderName; }

    public double getBalance() { return balance; }

    
    public List<Transaction> getHistory() {
        return Collections.unmodifiableList(history);
    }

    public void deposit(double amount) {
        deposit(amount, "DEPOSIT");
    }

    public void withdraw(double amount) throws InsufficientFundsException {
        withdraw(amount, "WITHDRAW");
    }

    
    void deposit(double amount, String type) {
        validateAmount(amount);
        balance += amount;
        record(type, amount);
    }

    
    void withdraw(double amount, String type) throws InsufficientFundsException {
        validateAmount(amount);
        if (!canWithdraw(amount)) {
            throw new InsufficientFundsException(String.format(
                    "Insufficient funds in %s: balance %.2f, requested %.2f.",
                    accountNumber, balance, amount));
        }
        balance -= amount;
        record(type, amount);
    }

    public String getStatement() {
        StringBuilder sb = new StringBuilder();
        sb.append("Statement for ").append(accountNumber)
          .append(" (").append(getAccountType()).append(") - ")
          .append(holderName).append("\n");
        sb.append(String.format("%-19s | %-13s | %10s | %10s%n",
                "Date", "Type", "Amount", "Balance after"));
        for (Transaction t : history) {
            sb.append(t).append("\n");
        }
        sb.append(String.format("Current balance: %.2f", balance));
        return sb.toString();
    }

    private void validateAmount(double amount) {
        if (Double.isNaN(amount) || Double.isInfinite(amount) || amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than zero.");
        }
    }

    private void record(String type, double amount) {
        history.add(new Transaction(type, amount, balance));
    }
}