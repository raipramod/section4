package com.smallbank.bank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank("Summit Bank");

        // Creating objects and composing them inside Bank
        SavingsAccount savings = new SavingsAccount("S101", "Alice Johnson", 1000.00, 3.5);
        CheckingAccount checking = new CheckingAccount("C202", "Bob Smith", 300.00, 200.00);

        bank.addAccount(savings);
        bank.addAccount(checking);

        try (Scanner scanner = new Scanner(System.in)) {
            int choice;
            do {
                System.out.println("\n1. View All Accounts");
                System.out.println("2. Deposit");
                System.out.println("3. Withdraw");
                System.out.println("4. Transfer");
                System.out.println("5. Apply Savings Interest");
                System.out.println("0. Exit");
                System.out.print("Choice: ");
                choice = scanner.nextInt();

                switch (choice) {
                    case 1 -> bank.printAllAccounts();
                    case 2 -> {
                        System.out.print("Account number: ");
                        BankAccount acc = bank.getAccount(scanner.next());
                        System.out.print("Amount: ");
                        double amt = scanner.nextDouble();
                        if (acc != null) acc.deposit(amt);
                        else System.out.println("Account not found.");
                    }
                    case 3 -> {
                        System.out.print("Account number: ");
                        BankAccount acc = bank.getAccount(scanner.next());
                        System.out.print("Amount: ");
                        double amt = scanner.nextDouble();
                        if (acc != null) acc.withdraw(amt);
                        else System.out.println("Account not found.");
                    }
                    case 4 -> {
                        System.out.print("From account: ");
                        String from = scanner.next();
                        System.out.print("To account: ");
                        String to = scanner.next();
                        System.out.print("Amount: ");
                        double amt = scanner.nextDouble();
                        bank.transfer(from, to, amt);
                    }
                    case 5 -> savings.applyInterest();
                    case 0 -> System.out.println("Goodbye.");
                    default -> System.out.println("Invalid choice.");
                }
            } while (choice != 0);
        }
    }
}
