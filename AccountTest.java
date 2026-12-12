import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * JUnit 5 tests for deposits, withdrawals, transfers and history.
 */
class AccountTest {
    private static final double DELTA = 0.001;

    private Bank bank;
    private SavingsAccount savings;   // balance 1000, minimum 500, interest 4%
    private CurrentAccount current;   // balance 200, overdraft limit 1000

    @BeforeEach
    void setUp() {
        bank = new Bank();
        savings = bank.openSavings("Asha", 1000, 500, 4);
        current = bank.openCurrent("Ravi", 200, 1000);
    }

    @Test
    void depositIncreasesBalance() {
        savings.deposit(250);
        assertEquals(1250, savings.getBalance(), DELTA);
    }

    @Test
    void zeroAndNegativeDepositsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> savings.deposit(0));
        assertThrows(IllegalArgumentException.class, () -> savings.deposit(-50));
        assertEquals(1000, savings.getBalance(), DELTA);
    }

    @Test
    void zeroAndNegativeWithdrawalsAreRejected() {
        assertThrows(IllegalArgumentException.class, () -> savings.withdraw(0));
        assertThrows(IllegalArgumentException.class, () -> savings.withdraw(-1));
        assertEquals(1000, savings.getBalance(), DELTA);
    }

    @Test
    void withdrawReducesBalance() throws InsufficientFundsException {
        savings.withdraw(300);
        assertEquals(700, savings.getBalance(), DELTA);
    }

    @Test
    void savingsCannotGoBelowMinimumBalance() {
        assertThrows(InsufficientFundsException.class, () -> savings.withdraw(600));
        assertEquals(1000, savings.getBalance(), DELTA);
    }

    @Test
    void currentAccountAllowsOverdraftUpToLimitOnly() throws InsufficientFundsException {
        current.withdraw(1100);                       // 200 - 1100 = -900 (allowed)
        assertEquals(-900, current.getBalance(), DELTA);
        assertThrows(InsufficientFundsException.class, () -> current.withdraw(200)); // would be -1100
        assertEquals(-900, current.getBalance(), DELTA);
    }

    @Test
    void transferMovesMoneyBetweenAccounts() throws InsufficientFundsException {
        bank.transfer(savings, current, 300);
        assertEquals(700, savings.getBalance(), DELTA);
        assertEquals(500, current.getBalance(), DELTA);
    }

    @Test
    void failedTransferLeavesBothBalancesUnchanged() {
        assertThrows(InsufficientFundsException.class, () -> bank.transfer(savings, current, 700));
        assertEquals(1000, savings.getBalance(), DELTA);
        assertEquals(200, current.getBalance(), DELTA);
    }

    @Test
    void transferToSameAccountIsRejected() {
        assertThrows(IllegalArgumentException.class, () -> bank.transfer(savings, savings, 10));
        assertEquals(1000, savings.getBalance(), DELTA);
    }

    @Test
    void historyRecordsEveryTransaction() throws InsufficientFundsException {
        savings.deposit(100);
        savings.withdraw(50);
        // OPEN, DEPOSIT, WITHDRAW
        assertEquals(3, savings.getHistory().size());
        Transaction last = savings.getHistory().get(2);
        assertEquals("WITHDRAW", last.getType());
        assertEquals(50, last.getAmount(), DELTA);
        assertEquals(1050, last.getBalanceAfter(), DELTA);
    }

    @Test
    void interestIsAddedToSavingsBalance() {
        double interest = savings.addInterest();
        assertEquals(40, interest, DELTA);
        assertEquals(1040, savings.getBalance(), DELTA);
    }
}