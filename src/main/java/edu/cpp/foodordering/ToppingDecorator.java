package edu.cpp.foodordering;

import java.math.BigDecimal;

/** Decorator: every topping wraps another Food and adds its own price. */
abstract class ToppingDecorator implements Food {
    private final Food wrapped;
    protected ToppingDecorator(Food wrapped) { this.wrapped = wrapped; }
    protected abstract BigDecimal extraPrice();
    public String name() { return wrapped.name(); }
    public BigDecimal price() { return wrapped.price().add(extraPrice()); }

    static Food apply(Food food, String topping) {
        return switch (topping) {
            case "cheese" -> new CheeseDecorator(food);
            case "avocado" -> new AvocadoDecorator(food);
            case "bacon" -> new BaconDecorator(food);
            default -> throw new IllegalArgumentException("Unknown topping: " + topping);
        };
    }
}
final class CheeseDecorator extends ToppingDecorator {
    CheeseDecorator(Food food) { super(food); }
    protected BigDecimal extraPrice() { return new BigDecimal("1.00"); }
}
final class AvocadoDecorator extends ToppingDecorator {
    AvocadoDecorator(Food food) { super(food); }
    protected BigDecimal extraPrice() { return new BigDecimal("2.00"); }
}
final class BaconDecorator extends ToppingDecorator {
    BaconDecorator(Food food) { super(food); }
    protected BigDecimal extraPrice() { return new BigDecimal("1.50"); }
}
