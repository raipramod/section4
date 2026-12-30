public class CashPayment extends Payment{
    @Override
    void pay(double amount) {
        System.out.println("Recieved $ " + amount + " in cash.");
    }
}
