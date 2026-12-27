public class PhoneMain {
    public static void main(String[] args) {

        Phone phone = new Phone();
        phone.brand = "Nokia";
        phone.price =66.66;
        phone.year = 2026;

        System.out.println(phone.getBrand());
        System.out.println(phone.getPrice());
        System.out.println(phone.year);

    }
}
