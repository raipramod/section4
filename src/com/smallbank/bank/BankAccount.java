package com.smallbank.bank;

public abstract class BankAccount {
    private final String accountNumber;
    private final String accountHolder;
    protected double balance;

    // declare the constructor
    public BankAccount(String accountNumber, String accountHolder, double intialBalance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = Math.max(0.0, intialBalance);
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolder() {
        return accountHolder;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void deposit(double amount ){
        if(amount <= 0){
            System.out.println("Deposit amount must be positive");
            return;
        }
        balance = balance + amount;
        //System.out.println();

        System.out.printf("[%s] Deposited $%.2f. New balance: $%.2f%n", accountNumber, amount, balance);
    }

    public abstract boolean withdraw(double amount);

    public void displayInfo(){

        System.out.printf("Account: %s | Holder: %s | Balance: $%.2f%n",
                accountNumber, accountHolder, balance);
    }
}
