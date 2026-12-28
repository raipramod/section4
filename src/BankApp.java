public class BankApp {
    public static void main(String[] args) {
        // Creating objects using the constructor
        BankAccount alice = new BankAccount("ACC-101", "Alice", 500.00);
        BankAccount bob = new BankAccount("ACC-102", "Bob", 200.00);

        System.out.println("=== INITIAL ACCOUNTS ===");
        alice.printSummary();
        bob.printSummary();

        // Test 1: Normal deposit and withdrawal
        alice.deposit(150.00);          // Expected balance: 650.00
        bob.withdraw(200.00);           // Expected: Bob withdraws exact balance -> 0.00

        // Test 2: Transfer more than balance (should NOT deposit to Bob)
        alice.transfer(bob, 1000.00);   // Expected: Transfer fails, balances unchanged

        // Test 3: Apply 12% annual interest for 1 month (should be 1% = 6.50 on 650)
        alice.applyInterest(12.0);

        // Test 4: Close Bob's account (should succeed if balance is 0)
        bob.closeAccount();

        System.out.println("\n=== FINAL ACCOUNTS ===");
        alice.printSummary();
        bob.printSummary();
    }
}
