public class RingMain {
    public static void main(String[] args) {
        RingImpl ring = new RingImpl("ny", 54.22);

        System.out.println(ring.getPrice());
        System.out.println(ring.getBrand());
    }
}
