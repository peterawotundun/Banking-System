package com.banking.model;

import com.banking.exception.InsufficientFundsException;
import java.io.Serializable;

public abstract class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String accountNumber;
    protected String accountHolder;
    protected double balance;

    public Account(String accountNumber, String accountHolder, double initialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = initialBalance;
    }

    public String getAccountNumber() { return accountNumber; }
    public String getAccountHolder() { return accountHolder; }
    public double getBalance() { return balance; }

    public synchronized void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(Thread.currentThread().getName() + " deposited $" + amount + " to " + accountNumber + ". New Balance: $" + balance);
        }
    }

    public synchronized void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance) {
            throw new InsufficientFundsException(Thread.currentThread().getName() + " failed withdrawal: Insufficient funds for account " + accountNumber);
        }
        balance -= amount;
        System.out.println(Thread.currentThread().getName() + " withdrew $" + amount + " from " + accountNumber + ". New Balance: $" + balance);
    }

    public abstract String getAccountType();

    @Override
    public String toString() {
        return String.format("%s [%s] - Holder: %s, Balance: $%.2f", getAccountType(), accountNumber, accountHolder, balance);
    }
}
