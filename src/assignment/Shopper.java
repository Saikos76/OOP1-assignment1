package assignment;

class Shopper extends Person {

    private Order order;

    public Shopper(String name, String email) {
        super(name, email);
    }

    public void setOrder(Order order) {
        this.order = order;
    }

    public Order getOrder() {
        return order;
    }
}
