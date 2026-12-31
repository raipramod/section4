package com.smallbank.bank;

import java.util.LinkedHashMap;
import java.util.Map;

public class Bank {
    private final String name;
    private final Map<String, BankAccount> accounts = new LinkedHashMap<>();

    public Bank(String name) {
        this.name = name;
    }

    public void addAccount(BankAccount account) {
        accounts.put(account.getAccountNumber(), account);
    }

    public BankAccount getAccount(String accountNumber) {
        return accounts.get(accountNumber);
    }

    public void transfer(String fromAccountNumber, String toAccountNumber, double amount) {
        BankAccount sender = accounts.get(fromAccountNumber);
        BankAccount receiver = accounts.get(toAccountNumber);

        if (sender == null || receiver == null) {
            System.out.println("Transfer failed: account not found.");
            return;
        }
        if (sender.withdraw(amount)) {
            receiver.deposit(amount);
            System.out.printf("Transfer of $%.2f from %s to %s completed.%n",
                    amount, fromAccountNumber, toAccountNumber);
        }
    }

    public void printAllAccounts() {
        System.out.printf("%n=== %s Accounts ===%n", name);
        for (BankAccount account : accounts.values()) {
            account.displayInfo();
        }
    }
}
