public class CreditCardPayment extends Payment{
    @Override
    void pay(double amount) {
        System.out.println("Charged $ " + amount + " to credit card.");
    }
}
