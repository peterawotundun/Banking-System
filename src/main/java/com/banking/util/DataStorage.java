package com.banking.util;

import com.banking.model.Account;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class DataStorage {
    private static final String FILE_NAME = "bank_data.ser";

    public static void saveAccounts(Map<String, Account> accounts) {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.err.println("Error saving bank data to file: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public static Map<String, Account> loadAccounts() {
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return new HashMap<>();
        }
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (Map<String, Account>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.err.println("Error loading bank data. Starting fresh. Detail: " + e.getMessage());
            return new HashMap<>();
        }
    }
}
