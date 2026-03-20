package com.banking.model;

public class SavingsAccount extends Account {
    private static final long serialVersionUID = 1L;
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance, double interestRate) {
        super(accountNumber, accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public synchronized void applyInterest() {
        double interest = balance * (interestRate / 100);
        deposit(interest);
        System.out.println("Applied interest to " + accountNumber);
    }

    @Override
    public String getAccountType() {
        return "Savings Account";
    }
}
