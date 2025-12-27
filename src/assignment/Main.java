package assignment;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Product[] products = {
                new Product("Laptop", 500000),
                new Product("Smartphone", 300000)
        };

        System.out.print("Name: ");
        String name = sc.nextLine();

        System.out.print("Email: ");
        String email = sc.nextLine();

        Shopper user = new Shopper(name, email);

        System.out.println("Laptop - 500000 тг");
        System.out.println("Smartphone - 300000 тг");

        System.out.print("Choice: ");
        int choice = sc.nextInt();

        System.out.print("Quantity: ");
        int quantity = sc.nextInt();

        Product selectedProduct = products[choice - 1];

        Order order = new Order(1, selectedProduct, quantity);
        user.setOrder(order);


        System.out.println(user);
        System.out.println(user.getOrder()
}
