package org.ordersService.ui;

import org.ordersService.entity.OrderEntity;
import org.ordersService.entity.Product;
import org.ordersService.service.OrderService;

import java.util.List;
import java.util.Scanner;

public class ConsoleUI {
    private final Scanner sc = new Scanner(System.in);
    private final OrderService service;
    public ConsoleUI(OrderService s) { this.service = s; }

    public void run() {
        seed();
        loop: while (true) {
            menu();
            switch (sc.nextLine().trim()) {
                case "1" -> listProducts();
                case "2" -> createProduct();
                case "3" -> order();
                case "4" -> listOrders();
                case "5" -> filterOrders();
                case "q","Q" -> { break loop; }
                default -> System.out.println("Invalid");
            }
        }
    }

    private void menu() {
        System.out.println("\n1 Products\n2 Create Product\n3 Place Order\n4 Orders\n5 Orders with min total\nq Quit");
        System.out.print("> ");
    }

    private void listProducts() {
        List<Product> ps = service.listProducts();
        if (ps.isEmpty()) System.out.println("No products");
        else ps.forEach(System.out::println);
    }

    private void createProduct() {
        System.out.print("Name: "); String n = sc.nextLine();
        System.out.print("Desc: "); String d = sc.nextLine();
        double p = readDouble("Price: ");
        System.out.println("Created " + service.createProduct(n, d, p));
    }

    private void order() {
        long id = readLong("Product ID: ");
        int q = readInt("Qty: ");
        try { System.out.println("Placed " + service.placeOrder(id, q)); }
        catch (Exception e) { System.out.println("Fail: " + e.getMessage()); }
    }

    private void listOrders() {
        List<OrderEntity> os = service.listOrders();
        if (os.isEmpty()) System.out.println("No orders");
        else os.forEach(System.out::println);
    }

    private void filterOrders() {
        double m = readDouble("Min total: ");
        List<OrderEntity> os = service.listOrdersMin(m);
        if (os.isEmpty()) System.out.println("No matches");
        else os.forEach(System.out::println);
    }

    private int readInt(String p) { while (true) { System.out.print(p); try { return Integer.parseInt(sc.nextLine().trim()); } catch (Exception e) {} } }
    private long readLong(String p) { while (true) { System.out.print(p); try { return Long.parseLong(sc.nextLine().trim()); } catch (Exception e) {} } }
    private double readDouble(String p) { while (true) { System.out.print(p); try { return Double.parseDouble(sc.nextLine().trim()); } catch (Exception e) {} } }

    private void seed() {
        if (service.listProducts().isEmpty()) {
            service.createProduct("Widget", "Basic", 9.99);
            service.createProduct("Gadget", "Advanced", 19.99);
            service.createProduct("Thing", "Fancy", 29.99);
        }
    }
}
