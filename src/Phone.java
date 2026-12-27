public class Phone {
    String brand;
    double price;
    int year;

    public Phone() {
    }

    public String getBrand() {
        return brand;
    }

    public double getPrice() {
        return price;
    }

    public int getYear() {
        return year;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        } else {
            System.out.println("Price can not be negative");
        }
    }

    public void setYear(int year) {
        this.year = year;
    }
}
