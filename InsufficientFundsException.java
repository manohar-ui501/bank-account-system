/**
 * Thrown when a withdrawal or transfer is not allowed because
 * the account does not have enough available funds.
 */
public class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}