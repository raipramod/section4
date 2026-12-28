public class VukImpl {
    private String name;
    private String author;
    private double price;
    private int copiesAvailable;

    public VukImpl(String name, String author, double price, int copiesAvailable) {
        this.name = name;
        this.author = author;
        this.price = price;
        this.copiesAvailable = Math.max(0, copiesAvailable);
    }

    public String getName() { return name; }
    public String getAuthor() { return author; }
    public double getPrice() { return price; }
    public int getCopiesAvailable() { return copiesAvailable; }

    public void setName(String name) {
        if (name != null && !name.isBlank()) {
            this.name = name;
        }
    }

    public void setAuthor(String author) {
        if (author != null && !author.isBlank()) {
            this.author = author;
        }
    }

    public void setPrice(double price) {
        if (price >= 0) {
            this.price = price;
        }
    }

    public boolean applyDiscount(double percent) {
        if (percent <= 0 || percent > 100) {
            return false;
        }
        this.price = this.price - (this.price * (percent / 100.0));
        return true;
    }

    public double getPriceWithTax(double taxRatePercent) {
        if (taxRatePercent < 0) {
            return price;
        }
        return price + (price * (taxRatePercent / 100.0));
    }

    public boolean borrowCopy() {
        if (copiesAvailable <= 0) {
            return false;
        }
        copiesAvailable--;
        return true;
    }

    public void returnCopy() {
        copiesAvailable++;
    }

    public boolean isExpensive(double threshold) {
        return price >= threshold;
    }

    public boolean matchesAuthor(String query) {
        return query != null && author != null && author.equalsIgnoreCase(query);
    }

    @Override
    public String toString() {
        return "VukImpl{name='" + name + "', author='" + author + "', price=" + price + ", copies=" + copiesAvailable + "}";
    }
}
