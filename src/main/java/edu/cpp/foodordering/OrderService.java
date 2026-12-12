package edu.cpp.foodordering;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/** Initial implementation: one service owns pricing, payment, storage and notifications. */
public class OrderService {
    private final List<Order> orders = new ArrayList<>();

    public record Order(int id, String food, List<String> toppings,
                        String payment, BigDecimal total, String status,
                        String notification) { }

    public Order placeOrder(String food, List<String> toppings, String payment) {
        String item = normalize(food);
        BigDecimal total;
        if (item.equals("burger")) {
            total = new BigDecimal("8.00");
        } else if (item.equals("pizza")) {
            total = new BigDecimal("10.00");
        } else if (item.equals("salad")) {
            total = new BigDecimal("7.00");
        } else {
            throw new IllegalArgumentException("Unknown food: " + food);
        }

        List<String> extras = new ArrayList<>();
        for (String topping : toppings) {
            String extra = normalize(topping);
            if (extra.equals("cheese")) {
                total = total.add(new BigDecimal("1.00"));
            } else if (extra.equals("avocado")) {
                total = total.add(new BigDecimal("2.00"));
            } else if (extra.equals("bacon")) {
                total = total.add(new BigDecimal("1.50"));
            } else {
                throw new IllegalArgumentException("Unknown topping: " + topping);
            }
            extras.add(extra);
        }

        String method = normalize(payment);
        String receipt;
        if (method.equals("card")) {
            receipt = "Simulated card payment approved";
        } else if (method.equals("cash")) {
            receipt = "Cash payment selected";
        } else {
            throw new IllegalArgumentException("Unknown payment: " + payment);
        }

        int id = orders.size() + 1;
        String notification = "Order #" + id + " confirmed. " + receipt + ".";
        Order order = new Order(id, item, List.copyOf(extras), method, total,
                "CONFIRMED", notification);
        orders.add(order);
        return order;
    }

    public List<Order> getOrders() {
        return List.copyOf(orders);
    }

    private String normalize(String input) {
        return input.trim().toLowerCase(Locale.ROOT);
    }
}
