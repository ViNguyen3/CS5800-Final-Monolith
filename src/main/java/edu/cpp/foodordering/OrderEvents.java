package edu.cpp.foodordering;

import java.util.ArrayList;
import java.util.List;

/** Observer: independent listeners receive confirmation events after storage. */
interface OrderObserver {
    void onConfirmed(OrderService.Order order);
}
final class OrderEvents {
    private final List<OrderObserver> observers = new ArrayList<>();
    void subscribe(OrderObserver observer) { observers.add(observer); }
    void publish(OrderService.Order order) {
        for (OrderObserver observer : List.copyOf(observers)) observer.onConfirmed(order);
    }
}
final class NotificationObserver implements OrderObserver {
    private final List<String> delivered = new ArrayList<>();
    static String format(int id, String paymentReceipt) {
        return "Order #" + id + " confirmed. " + paymentReceipt + ".";
    }
    public void onConfirmed(OrderService.Order order) { delivered.add(order.notification()); }
    List<String> delivered() { return List.copyOf(delivered); }
}
final class AuditObserver implements OrderObserver {
    private final List<Integer> confirmedIds = new ArrayList<>();
    public void onConfirmed(OrderService.Order order) { confirmedIds.add(order.id()); }
    List<Integer> confirmedIds() { return List.copyOf(confirmedIds); }
}
