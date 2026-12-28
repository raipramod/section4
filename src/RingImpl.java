public class RingImpl {
    String brand;
    double price;

    public RingImpl(String brand, double price){
        this.brand=brand;
        this.price=price;
    }

    public RingImpl(){
        System.out.println("Object is created...");
    }
    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(double price) {
        this.price = price;
    }
}
