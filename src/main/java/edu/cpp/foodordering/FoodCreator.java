package edu.cpp.foodordering;

import java.math.BigDecimal;

/** Factory Method: subclasses decide which food product to create. */
abstract class FoodCreator {
    public final Food create() { return createFood(); }
    protected abstract Food createFood();
}

final class BurgerCreator extends FoodCreator {
    protected Food createFood() { return new BasicFood("burger", new BigDecimal("8.00")); }
}
final class PizzaCreator extends FoodCreator {
    protected Food createFood() { return new BasicFood("pizza", new BigDecimal("10.00")); }
}
final class SaladCreator extends FoodCreator {
    protected Food createFood() { return new BasicFood("salad", new BigDecimal("7.00")); }
}
