package com.banking.model;

import com.banking.exception.InsufficientFundsException;

public class CheckingAccount extends Account {
    private static final long serialVersionUID = 1L;
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String accountHolder, double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolder, initialBalance);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public synchronized void withdraw(double amount) throws InsufficientFundsException {
        if (amount > balance + overdraftLimit) {
            throw new InsufficientFundsException(Thread.currentThread().getName() + " failed withdrawal: Exceeded overdraft limit for account " + accountNumber);
        }
        balance -= amount;
        System.out.println(Thread.currentThread().getName() + " withdrew $" + amount + " from " + accountNumber + ". New Balance: $" + balance);
    }

    @Override
    public String getAccountType() {
        return "Checking Account";
    }
}
