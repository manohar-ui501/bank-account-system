import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * One entry in an account's transaction history (immutable).
 */
public class Transaction {
    private static final DateTimeFormatter FORMAT =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    private final LocalDateTime date;
    private final String type;
    private final double amount;
    private final double balanceAfter;

    public Transaction(String type, double amount, double balanceAfter) {
        this.date = LocalDateTime.now();
        this.type = type;
        this.amount = amount;
        this.balanceAfter = balanceAfter;
    }

    public LocalDateTime getDate() { return date; }

    public String getType() { return type; }

    public double getAmount() { return amount; }

    public double getBalanceAfter() { return balanceAfter; }

    @Override
    public String toString() {
        return String.format("%-19s | %-13s | %10.2f | %10.2f",
                date.format(FORMAT), type, amount, balanceAfter);
    }
}