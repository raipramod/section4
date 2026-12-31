package com.smallbank.bank;

public class CheckingAccount extends BankAccount {
    private final double overdraftLimit;

    public CheckingAccount(String accountNumber, String accountHolder, double initialBalance, double overdraftLimit) {
        super(accountNumber, accountHolder, initialBalance);
        this.overdraftLimit = Math.max(0.0, overdraftLimit);
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > (balance + overdraftLimit)) {
            System.out.printf("[%s] Withdrawal failed: exceeds balance and overdraft limit.%n", getAccountNumber());
            return false;
        }
        balance -= amount; // balance = balance - amount
        System.out.printf("[%s] Withdrew $%.2f. New balance: $%.2f%n", getAccountNumber(), amount, balance);
        return true;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("   -> Type: Checking | Overdraft Limit: $%.2f%n", overdraftLimit);
    }
}
