package assignment;

class Order {
    private int orderId;
    private Product product;
    private int quantity;

    public Order(int orderId, Product product, int quantity) {
        this.orderId = orderId;
        this.product = product;
        this.quantity = quantity;
    }

    public int getOrderId() {
        return orderId;
    }

    public double getTotalPrice() {
        return product.getPrice() * quantity;
    }

    public String toString() {
        return product.getName() + ": " + quantity + " шт = " + getTotalPrice() + " тг";
    }

    public boolean equals(Object other) {
        Order o = (Order) other;
        return orderId == o.orderId;
    }

    public int hashCode() {
        return orderId;
    }
}
