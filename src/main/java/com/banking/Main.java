package com.banking;

import com.banking.exception.AccountNotFoundException;
import com.banking.exception.InsufficientFundsException;
import com.banking.model.CheckingAccount;
import com.banking.model.SavingsAccount;
import com.banking.service.BankService;

import java.util.Scanner;
import java.util.UUID;

public class Main {
    private static final BankService bankService = new BankService();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== Core Banking System ===");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Checking Account");
            System.out.println("3. Deposit Money");
            System.out.println("4. Withdraw Money");
            System.out.println("5. Transfer Funds");
            System.out.println("6. View All Accounts");
            System.out.println("7. Run Concurrent Transfer Test (Multi-threading Example)");
            System.out.println("8. Exit");
            System.out.print("Choose an option: ");

            String choice = scanner.nextLine();

            try {
                switch (choice) {
                    case "1": createAccount(true); break;
                    case "2": createAccount(false); break;
                    case "3": performDeposit(); break;
                    case "4": performWithdraw(); break;
                    case "5": performTransfer(); break;
                    case "6": bankService.printAllAccounts(); break;
                    case "7": runConcurrentTest(); break;
                    case "8":
                        System.out.println("Thank you for using the Banking System.");
                        return;
                    default:
                        System.out.println("Invalid option. Please enter 1-8.");
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void createAccount(boolean isSavings) {
        try {
            System.out.print("Enter account holder name: ");
            String name = scanner.nextLine();
            System.out.print("Enter initial deposit: ");
            double initial = Double.parseDouble(scanner.nextLine());
            String accNum = UUID.randomUUID().toString().substring(0, 8).toUpperCase();

            if (isSavings) {
                System.out.print("Enter interest rate (%): ");
                double rate = Double.parseDouble(scanner.nextLine());
                bankService.addAccount(new SavingsAccount(accNum, name, initial, rate));
            } else {
                System.out.print("Enter overdraft limit: ");
                double limit = Double.parseDouble(scanner.nextLine());
                bankService.addAccount(new CheckingAccount(accNum, name, initial, limit));
            }
            System.out.println("Account created successfully. Account Number: " + accNum);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format entered.");
        }
    }

    private static void performDeposit() throws AccountNotFoundException {
        try {
            System.out.print("Enter account number: ");
            String accNum = scanner.nextLine();
            System.out.print("Enter amount to deposit: ");
            double amount = Double.parseDouble(scanner.nextLine());
            bankService.deposit(accNum, amount);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format entered.");
        }
    }

    private static void performWithdraw() throws AccountNotFoundException, InsufficientFundsException {
        try {
            System.out.print("Enter account number: ");
            String accNum = scanner.nextLine();
            System.out.print("Enter amount to withdraw: ");
            double amount = Double.parseDouble(scanner.nextLine());
            bankService.withdraw(accNum, amount);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format entered.");
        }
    }

    private static void performTransfer() throws AccountNotFoundException, InsufficientFundsException {
        try {
            System.out.print("Enter Source Account Number: ");
            String fromAcc = scanner.nextLine();
            System.out.print("Enter Destination Account Number: ");
            String toAcc = scanner.nextLine();
            System.out.print("Enter amount to transfer: ");
            double amount = Double.parseDouble(scanner.nextLine());
            bankService.transfer(fromAcc, toAcc, amount);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number format entered.");
        }
    }

    private static void runConcurrentTest() {
        System.out.println("\n--- Setting up two test accounts for Multi-threading test ---");
        String acc1 = "TEST-" + UUID.randomUUID().toString().substring(0, 4);
        String acc2 = "TEST-" + UUID.randomUUID().toString().substring(0, 4);
        
        bankService.addAccount(new SavingsAccount(acc1, "Thread-1", 1000, 5));
        bankService.addAccount(new SavingsAccount(acc2, "Thread-2", 1000, 5));

        System.out.println("Starting 10 concurrent transfers of $10 each between " + acc1 + " and " + acc2 + "...");
        
        Thread[] threads = new Thread[10];
        for (int i = 0; i < 10; i++) {
            boolean from1to2 = (i % 2 == 0);
            threads[i] = new Thread(() -> {
                try {
                    if (from1to2) {
                        bankService.transfer(acc1, acc2, 10);
                    } else {
                        bankService.transfer(acc2, acc1, 10);
                    }
                } catch (Exception e) {
                    System.out.println(Thread.currentThread().getName() + " Error: " + e.getMessage());
                }
            }, "TransferThread-" + i);
        }

        for (Thread t : threads) {
            t.start();
        }

        for (Thread t : threads) {
            try {
                t.join();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }

        System.out.println("\nConcurrent test completed. Final Balances:");
        try {
            System.out.println(bankService.getAccount(acc1));
            System.out.println(bankService.getAccount(acc2));
        } catch (AccountNotFoundException e) {
            e.printStackTrace();
        }
    }
}
