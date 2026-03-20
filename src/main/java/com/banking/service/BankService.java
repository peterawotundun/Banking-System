package com.banking.service;

import com.banking.exception.AccountNotFoundException;
import com.banking.exception.InsufficientFundsException;
import com.banking.model.Account;
import com.banking.util.DataStorage;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class BankService {
    private Map<String, Account> accounts;

    public BankService() {
        // Use ConcurrentHashMap for thread safety across the collection itself
        Map<String, Account> loaded = DataStorage.loadAccounts();
        this.accounts = new ConcurrentHashMap<>(loaded);
    }

    public void addAccount(Account account) {
        accounts.put(account.getAccountNumber(), account);
        save();
    }

    public Account getAccount(String accountNumber) throws AccountNotFoundException {
        Account account = accounts.get(accountNumber);
        if (account == null) {
            throw new AccountNotFoundException("Account " + accountNumber + " not found.");
        }
        return account;
    }

    public void deposit(String accountNumber, double amount) throws AccountNotFoundException {
        Account account = getAccount(accountNumber);
        account.deposit(amount);
        save();
    }

    public void withdraw(String accountNumber, double amount) throws AccountNotFoundException, InsufficientFundsException {
        Account account = getAccount(accountNumber);
        account.withdraw(amount);
        save();
    }

    public void transfer(String fromAccountNum, String toAccountNum, double amount) throws AccountNotFoundException, InsufficientFundsException {
        Account fromAccount = getAccount(fromAccountNum);
        Account toAccount = getAccount(toAccountNum);

        // Lock accounts in a consistent order to prevent deadlocks
        Account firstLock = fromAccountNum.compareTo(toAccountNum) < 0 ? fromAccount : toAccount;
        Account secondLock = fromAccountNum.compareTo(toAccountNum) < 0 ? toAccount : fromAccount;

        synchronized (firstLock) {
            synchronized (secondLock) {
                fromAccount.withdraw(amount);
                toAccount.deposit(amount);
            }
        }
        
        System.out.println(Thread.currentThread().getName() + " successfully transferred $" + amount + " from " + fromAccountNum + " to " + toAccountNum);
        save();
    }

    public void printAllAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }
        for (Account acc : accounts.values()) {
            System.out.println(acc);
        }
    }

    private synchronized void save() {
        // Saving the concurrent structure explicitly by locking this method
        DataStorage.saveAccounts(accounts);
    }
}
