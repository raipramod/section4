package com.abc.bankac;

public class BankAccount {

    // decalare variables for bank ac
    private String accountHolderName;
    private long accountNumber;
    private double balance;

    // constructor
    public BankAccount(String name, long accountNumber, double intialBalance){
        this.accountHolderName = name;
        this.accountNumber = accountNumber;
        this.balance = intialBalance;
    }

    // create deposit method

    public void deposit(double amount){
        if (amount > 0){
            balance = balance + amount;
            System.out.println("Deposited...");
        }else{
            System.out.println("Invalid deposit");
        }
    }

    // create withdraw method

    public void withdraw(double amount){
        if(amount <= 0){
            System.out.println("Invalid amount");
        } else if (amount <= balance) {
            balance = balance-amount;
            System.out.println("Withdrawal succesfully");
        }else {
            System.out.println("Insufficient amount");
        }
    }

    public void checkBalance(){
        System.out.println("Current balance : $" + balance);
    }

    public void displayAcountDetails(){
        System.out.println("Avvount Holder: " + accountHolderName);
        System.out.println("Acount Number: " + accountNumber);
        System.out.println("Balance: $ " + balance);
    }

}
