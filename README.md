# Bank Account System (OOP)

A Java console app that models a bank using encapsulation, inheritance and custom exceptions.

## Features
- Abstract `Account` class (account number, holder name, private balance) with `deposit()` and `withdraw()`
- `SavingsAccount`: minimum balance rule and interest
- `CurrentAccount`: overdraft limit
- Custom checked `InsufficientFundsException` when a withdrawal is not allowed
- Transaction history per account (date, type, amount, balance after)
- Menu: open account, deposit, withdraw, transfer, print statement, add interest
- JUnit 5 tests for deposits, withdrawals and transfers

## Rules checked
- Balance is private and changes only through `deposit()` / `withdraw()`
- Zero and negative amounts are rejected
- A failed transfer leaves both balances unchanged (the withdrawal runs first)
- Invalid text input in the menu does not crash the program

## Defaults used by the menu
- Savings: minimum balance 500, interest 4%
- Current: overdraft limit 1000

## Files
| File | Purpose |
|------|---------|
| `Account.java` | Abstract base class |
| `SavingsAccount.java` | Minimum balance + interest |
| `CurrentAccount.java` | Overdraft limit |
| `InsufficientFundsException.java` | Custom exception |
| `Transaction.java` | One history entry |
| `Bank.java` | Opens accounts and performs transfers |
| `Main.java` | Console menu |
| `AccountTest.java` | JUnit 5 tests |

## Compile and run (JDK 8+)
```
javac Account.java SavingsAccount.java CurrentAccount.java InsufficientFundsException.java Transaction.java Bank.java Main.java
java Main
```

## Run the tests
**VS Code:** install "Extension Pack for Java", open `AccountTest.java`, open the Testing panel (flask icon), choose **Enable Java Tests → JUnit**, then click Run.

**Command line:** download `junit-platform-console-standalone-1.10.2.jar` from Maven Central into this folder, then:
```
javac -cp junit-platform-console-standalone-1.10.2.jar -d out *.java
java -jar junit-platform-console-standalone-1.10.2.jar -cp out --scan-classpath
```
# output
=== Bank Account System ===
1. Open account
2. Deposit
3. Withdraw
4. Transfer
5. Print statement
6. Add interest (savings)
7. Exit
Choose an option: 1
Holder name: maddirala manohar reddy
Account type (1 = Savings, 2 = Current): 1
Opening balance: 1000
(Savings: minimum balance 500.0, interest 4.0%)
Account opened. Account number: ACC1001

=== Bank Account System ===
1. Open account
2. Deposit
3. Withdraw
4. Transfer
5. Print statement
6. Add interest (savings)
7. Exit
Choose an option: 1
Holder name: ravi
Account type (1 = Savings, 2 = Current): 2
Opening balance: 500
(Current: overdraft limit 1000.0)
Account opened. Account number: ACC1002

=== Bank Account System ===
1. Open account
2. Deposit
3. Withdraw
4. Transfer
5. Print statement
6. Add interest (savings)
7. Exit
Choose an option: 2
Account number: ACC1001
Amount to deposit: 250
Deposit successful. New balance: 1250.00

=== Bank Account System ===
1. Open account
2. Deposit
3. Withdraw
4. Transfer
5. Print statement
6. Add interest (savings)
7. Exit
Choose an option: 2
Account number: ACC1001
Amount to deposit: -50
Error: Amount must be greater than zero.

=== Bank Account System ===
1. Open account
2. Deposit
3. Withdraw
4. Transfer
5. Print statement
6. Add interest (savings)
7. Exit
Choose an option: 3
Account number: ACC1001
Amount to withdraw: 800
Error: Insufficient funds in ACC1001: balance 1250.00, requested 800.00.

=== Bank Account System ===
1. Open account
2. Deposit
3. Withdraw
4. Transfer
5. Print statement
6. Add interest (savings)
7. Exit
Choose an option: 3
Account number: ACC1001
Amount to withdraw: 200
Withdrawal successful. New balance: 1050.00

=== Bank Account System ===
1. Open account
2. Deposit
3. Withdraw
4. Transfer
5. Print statement
6. Add interest (savings)
7. Exit
Choose an option: 4
From account number: Acc1001
To account number: ACC1002
Amount to transfer: 300
Transfer successful.

=== Bank Account System ===
1. Open account
2. Deposit
3. Withdraw
4. Transfer
5. Print statement
6. Add interest (savings)
7. Exit
Choose an option: 4
From account number: ACC1001,ACC1002,5000
To account number: ACC1002
Amount to transfer: 5000
Error: No account found with number ACC1001,ACC1002,5000.

=== Bank Account System ===
1. Open account
2. Deposit
3. Withdraw
4. Transfer
5. Print statement
6. Add interest (savings)
7. Exit
Choose an option: 5
Account number: ACC1001
Statement for ACC1001 (Savings) - maddirala manohar reddy
Date                | Type          |     Amount | Balance after
2026-12-12 11:48:22 | OPEN          |    1000.00 |    1000.00
2026-12-12 11:49:12 | DEPOSIT       |     250.00 |    1250.00
2026-12-12 11:50:45 | WITHDRAW      |     200.00 |    1050.00
2026-12-12 11:51:25 | TRANSFER OUT  |     300.00 |     750.00
Current balance: 750.00

=== Bank Account System ===
1. Open account
2. Deposit
3. Withdraw
4. Transfer
5. Print statement
6. Add interest (savings)
7. Exit
Choose an option: 7
Goodbye!