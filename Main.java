import java.util.Scanner;

/**
 * Console menu for the bank: open account, deposit, withdraw, transfer,
 * print a statement and add interest.
 */
public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Bank BANK = new Bank();

    private static final double SAVINGS_MIN_BALANCE = 500;
    private static final double SAVINGS_INTEREST_RATE = 4.0; // percent
    private static final double CURRENT_OVERDRAFT_LIMIT = 1000;

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            printMenu();
            int choice = readInt("Choose an option: ", 1, 7);
            try {
                switch (choice) {
                    case 1: openAccount(); break;
                    case 2: deposit(); break;
                    case 3: withdraw(); break;
                    case 4: transfer(); break;
                    case 5: printStatement(); break;
                    case 6: addInterest(); break;
                    default:
                        running = false;
                        System.out.println("Goodbye!");
                }
            } catch (IllegalArgumentException | InsufficientFundsException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Bank Account System ===");
        System.out.println("1. Open account");
        System.out.println("2. Deposit");
        System.out.println("3. Withdraw");
        System.out.println("4. Transfer");
        System.out.println("5. Print statement");
        System.out.println("6. Add interest (savings)");
        System.out.println("7. Exit");
    }

    private static void openAccount() {
        String holder = readLine("Holder name: ");
        int type = readInt("Account type (1 = Savings, 2 = Current): ", 1, 2);
        double opening = readDouble("Opening balance: ");
        Account account;
        if (type == 1) {
            account = BANK.openSavings(holder, opening, SAVINGS_MIN_BALANCE, SAVINGS_INTEREST_RATE);
            System.out.println("(Savings: minimum balance " + SAVINGS_MIN_BALANCE
                    + ", interest " + SAVINGS_INTEREST_RATE + "%)");
        } else {
            account = BANK.openCurrent(holder, opening, CURRENT_OVERDRAFT_LIMIT);
            System.out.println("(Current: overdraft limit " + CURRENT_OVERDRAFT_LIMIT + ")");
        }
        System.out.println("Account opened. Account number: " + account.getAccountNumber());
    }

    private static void deposit() {
        Account account = BANK.findAccount(readLine("Account number: "));
        account.deposit(readDouble("Amount to deposit: "));
        System.out.printf("Deposit successful. New balance: %.2f%n", account.getBalance());
    }

    private static void withdraw() throws InsufficientFundsException {
        Account account = BANK.findAccount(readLine("Account number: "));
        account.withdraw(readDouble("Amount to withdraw: "));
        System.out.printf("Withdrawal successful. New balance: %.2f%n", account.getBalance());
    }

    private static void transfer() throws InsufficientFundsException {
        String from = readLine("From account number: ");
        String to = readLine("To account number: ");
        double amount = readDouble("Amount to transfer: ");
        BANK.transfer(from, to, amount);
        System.out.println("Transfer successful.");
    }

    private static void printStatement() {
        Account account = BANK.findAccount(readLine("Account number: "));
        System.out.println(account.getStatement());
    }

    private static void addInterest() {
        Account account = BANK.findAccount(readLine("Account number: "));
        if (account instanceof SavingsAccount) {
            double interest = ((SavingsAccount) account).addInterest();
            System.out.printf("Interest added: %.2f. New balance: %.2f%n", interest, account.getBalance());
        } else {
            System.out.println("Interest applies only to savings accounts.");
        }
    }

    private static String readLine(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    /** Keeps asking until the user types a whole number in [min, max]. */
    private static int readInt(String prompt, int min, int max) {
        while (true) {
            String line = readLine(prompt);
            try {
                int value = Integer.parseInt(line);
                if (value >= min && value <= max) {
                    return value;
                }
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a whole number.");
            }
        }
    }

    /** Keeps asking until the user types a valid number. */
    private static double readDouble(String prompt) {
        while (true) {
            String line = readLine(prompt);
            try {
                return Double.parseDouble(line);
            } catch (NumberFormatException e) {
                System.out.println("Invalid input. Please enter a number.");
            }
        }
    }
}