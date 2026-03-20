# Banking System

A Core Java banking simulation environment handling accounts, concurrent transfers, and loans via the console.

## Skills Demonstrated
- **OOP & Inheritance**: Features polymorphic classes using an abstract `Account` type, branching into `CheckingAccount` and `SavingsAccount`. 
- **Exception Handling**: Features cleanly designed functional custom exceptions (`InsufficientFundsException`, `AccountNotFoundException`).
- **File I/O**: Stores Java Objects natively via Object Serialization streams seamlessly maintaining bank stability in between boots.
- **Multi-threading**: Demonstrates resolving potential race conditions correctly. The transactions use synchronized locking with safe deadlock-avoidance routines for concurrent multi-thread support.

## Features
- **Accounts**: Supports `Checking` and `Savings` accounts with custom rates/limits functionality.
- **Transaction Engine**: Safely process Deposit and Withdrawals correctly.
- **Transfers**: Fully synchronized cross-account transfers.
- **Concurrency Setup**: Menu option `7` automatically triggers a multi-thread test dispatching overlapping Thread executions natively simulating High concurrent throughput.

## Getting Started
To compile and run this application simply run from root folder using Maven or standard javac:

```bash
mvn clean package
java -cp target/classes com.banking.Main
```

Alternatively using the standard JDK directly (Java 11 or higher):

```bash
javac src/main/java/com/banking/**/*.java -d out
java -cp out com.banking.Main
```
