package edu.cpp.foodordering;

import java.util.ArrayList;
import java.util.List;

/** Session-local order storage; intentionally not a global singleton. */
final class OrderRepository {
    private final List<OrderService.Order> orders = new ArrayList<>();
    int nextId() { return orders.size() + 1; }
    void save(OrderService.Order order) { orders.add(order); }
    List<OrderService.Order> all() { return List.copyOf(orders); }
}
