public class PaymentApp {
    public static void main(String[] args) {
        Payment py1 = new CreditCardPayment();
        Payment py2 = new CashPayment();

        py1.pay(34);
        py2.pay(544.3);
    }
}
