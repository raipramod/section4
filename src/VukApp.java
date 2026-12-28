public class VukApp {
    public static void main(String[] args) {
        VukImpl vuk1 = new VukImpl("pal", "jay", 89, 2);
        VukImpl vuk2 = new VukImpl("ra", "doe", 43.2, 1);

        boolean discounted = vuk1.applyDiscount(10);      // 89 -> 80.1
        double withTax = vuk1.getPriceWithTax(8.5);       // read-only check; price stays 80.1
        boolean borrowed1 = vuk2.borrowCopy();            // 1 -> 0
        boolean borrowed2 = vuk2.borrowCopy();            // should return false (0 copies left)
        vuk2.returnCopy();                                // 0 -> 1

        System.out.println("Discounted: " + discounted + " | " + vuk1);
        System.out.println("With tax: " + withTax);
        System.out.println("Borrow 1/2: " + borrowed1 + "/" + borrowed2 + " | " + vuk2);
        System.out.println("Matches author: " + vuk1.matchesAuthor("JAY"));
        System.out.println("Expensive (>=75): " + vuk1.isExpensive(75));
    }
}
