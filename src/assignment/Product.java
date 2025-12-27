package assignment;

class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public double getPrice() {
        return price;
    }

    public String getName() {
        return name;
    }

    public String toString() {
        return name + " - " + price + " тг";
    }

    public boolean equals(Object other) {
        Product p = (Product) other;
        return name.equals(p.name);
    }

    public int hashCode() {
        return name.hashCode();
    }
}
