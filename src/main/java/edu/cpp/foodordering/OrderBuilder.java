package edu.cpp.foodordering;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/** Builder: construct an immutable order step by step. */
final class OrderBuilder {
    private final int id;
    private final String food;
    private final List<String> toppings = new ArrayList<>();
    private String payment;
    private BigDecimal total;
    private String notification;

    OrderBuilder(int id, String food) { this.id = id; this.food = Objects.requireNonNull(food); }
    OrderBuilder addTopping(String topping) { toppings.add(topping); return this; }
    OrderBuilder payment(String value) { payment = value; return this; }
    OrderBuilder total(BigDecimal value) { total = value; return this; }
    OrderBuilder notification(String value) { notification = value; return this; }
    OrderService.Order build() {
        return new OrderService.Order(id, food, List.copyOf(toppings),
                Objects.requireNonNull(payment), Objects.requireNonNull(total),
                "CONFIRMED", Objects.requireNonNull(notification));
    }
}
