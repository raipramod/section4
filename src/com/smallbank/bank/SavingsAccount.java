package com.smallbank.bank;

public class SavingsAccount extends BankAccount {
    private final double interestRate;

    public SavingsAccount(String accountNumber, String accountHolder, double initialBalance, double interestRate) {
        super(accountNumber, accountHolder, initialBalance);
        this.interestRate = interestRate;
    }

    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.printf("[%s] Withdrawal failed: insufficient funds or invalid amount.%n", getAccountNumber());
            return false;
        }
        balance -= amount;
        System.out.printf("[%s] Withdrew $%.2f. New balance: $%.2f%n", getAccountNumber(), amount, balance);
        return true;
    }

    public void applyInterest() {
        double interest = balance * (interestRate / 100.0);
        balance += interest;
        System.out.printf("[%s] Applied %.2f%% interest (+$%.2f). New balance: $%.2f%n",
                getAccountNumber(), interestRate, interest, balance);
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("   -> Type: Savings | Interest Rate: %.2f%%%n", interestRate);
    }
}
