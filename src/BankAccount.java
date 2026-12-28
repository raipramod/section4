public class BankAccount {
    // Field (instance) variables
    // declare fields in bank account
    String accountNumber;
    String holderName;
    double balance;
    boolean isActive;
    int transactionCount;

    // Constructor
    public BankAccount(String accountNumber, String holderName, double initialDeposit) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = initialDeposit;
        this.isActive = true;
        this.transactionCount = 0;
    }

    // Method: Deposit money
    public void deposit(double amount) {
        if (!isActive) {
            System.out.println("Account " + accountNumber + " is closed. Deposit failed.");
            return;
        }
        if (amount > 0) {
            balance = balance + amount;
            transactionCount++;
            System.out.println(holderName + " deposited $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    // Method: Withdraw money
    public boolean withdraw(double amount) {
        if (!isActive) {
            System.out.println("Account " + accountNumber + " is closed. Withdrawal failed.");
            return false;
        }
        // BUG #1: Look carefully at the condition when withdrawing the exact balance
        if (amount > 0 && amount < balance) {
            balance = balance - amount;
            transactionCount++;
            System.out.println(holderName + " withdrew $" + amount);
            return true;
        } else {
            System.out.println("Insufficient funds or invalid amount for " + holderName);
            return false;
        }
    }

    // Method: Transfer money from this account to another account
    public void transfer(BankAccount recipient, double amount) {
        System.out.println("\n--- Transferring $" + amount + " from " + holderName + " to " + recipient.holderName + " ---");
        // BUG #2: What happens if the withdrawal fails?
        this.withdraw(amount);
        recipient.deposit(amount);
    }

    // Method: Apply simple monthly interest
    public void applyInterest(double annualRatePercent) {
        if (!isActive) {
            return;
        }
        // BUG #3: Check how the monthly interest is calculated
        double monthlyInterest = balance * (annualRatePercent / 100);
        balance = balance + monthlyInterest;
        System.out.println("Interest of $" + monthlyInterest + " applied to " + holderName);
    }

    // Method: Close the account
    public void closeAccount() {
        // BUG #4: Is it assigning or comparing?
        if (balance == 0) {
            isActive = false;
            System.out.println("Account " + accountNumber + " closed successfully.");
        } else {
            System.out.println("Cannot close account " + accountNumber + ". Withdraw remaining balance: $" + balance);
        }
    }

    // Method: Print account summary
    public void printSummary() {
        System.out.println("\n=================================");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Account Holder : " + holderName);
        System.out.println("Balance        : $" + balance);
        System.out.println("Status         : " + (isActive ? "ACTIVE" : "CLOSED"));
        System.out.println("Transactions   : " + transactionCount);
        System.out.println("=================================");
    }
}
