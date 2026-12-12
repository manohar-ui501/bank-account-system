import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Keeps all accounts and performs transfers between them.
 */
public class Bank {
    private final Map<String, Account> accounts = new LinkedHashMap<>();
    private int nextNumber = 1001;

    public SavingsAccount openSavings(String holder, double openingBalance,
                                      double minimumBalance, double interestRate) {
        SavingsAccount account = new SavingsAccount(
                newAccountNumber(), holder, openingBalance, minimumBalance, interestRate);
        accounts.put(account.getAccountNumber(), account);
        nextNumber++;
        return account;
    }

    public CurrentAccount openCurrent(String holder, double openingBalance, double overdraftLimit) {
        CurrentAccount account = new CurrentAccount(
                newAccountNumber(), holder, openingBalance, overdraftLimit);
        accounts.put(account.getAccountNumber(), account);
        nextNumber++;
        return account;
    }

    public Account findAccount(String accountNumber) {
        Account account = accounts.get(accountNumber == null ? "" : accountNumber.trim().toUpperCase());
        if (account == null) {
            throw new IllegalArgumentException("No account found with number " + accountNumber + ".");
        }
        return account;
    }

    public void transfer(String fromNumber, String toNumber, double amount)
            throws InsufficientFundsException {
        transfer(findAccount(fromNumber), findAccount(toNumber), amount);
    }

    /**
     * Moves money between two accounts. The withdrawal happens first, so if it
     * fails (for example, insufficient funds) neither balance changes.
     */
    public void transfer(Account from, Account to, double amount)
            throws InsufficientFundsException {
        if (from == to) {
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        }
        from.withdraw(amount, "TRANSFER OUT");
        to.deposit(amount, "TRANSFER IN");
    }

    private String newAccountNumber() {
        return "ACC" + nextNumber;
    }
}