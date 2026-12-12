package edu.cpp.foodordering;

import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class FoodOrderingApp {
    public static void main(String[] args) {
        OrderService service = new OrderService();
        System.out.println("=== Food Ordering System ===");
        if (args.length == 1 && args[0].equals("--demo")) {
            printReceipt(service.placeOrder("burger", List.of("cheese", "bacon"), "card"));
            printReceipt(service.placeOrder("pizza", List.of("avocado"), "cash"));
            return;
        }
        try (Scanner scanner = new Scanner(System.in)) {
            while (true) {
                System.out.println("\nMenu: burger $8.00 | pizza $10.00 | salad $7.00");
                System.out.print("Food (or exit): ");
                if (!scanner.hasNextLine()) return;
                String food = scanner.nextLine();
                if (food.trim().equalsIgnoreCase("exit")) return;
                System.out.print("Toppings (cheese $1, avocado $2, bacon $1.50; comma-separated or blank): ");
                if (!scanner.hasNextLine()) return;
                String input = scanner.nextLine();
                List<String> toppings = input.isBlank() ? List.of() : Arrays.asList(input.split(","));
                System.out.print("Payment (card or cash): ");
                if (!scanner.hasNextLine()) return;
                try {
                    printReceipt(service.placeOrder(food, toppings, scanner.nextLine()));
                } catch (IllegalArgumentException ex) {
                    System.out.println("Order rejected: " + ex.getMessage());
                }
            }
        }
    }

    private static void printReceipt(OrderService.Order order) {
        System.out.println("Order #" + order.id() + " | " + order.food() + " | " + order.toppings());
        System.out.println("Total: $" + order.total().toPlainString());
        System.out.println("Status: " + order.status());
        System.out.println(order.notification());
    }
}
