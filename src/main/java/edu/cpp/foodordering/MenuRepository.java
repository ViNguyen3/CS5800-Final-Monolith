package edu.cpp.foodordering;

import java.util.Map;

/** Singleton: one immutable menu catalog, shared by all ordering services. */
public final class MenuRepository {
    private static final MenuRepository INSTANCE = new MenuRepository();
    private final Map<String, FoodCreator> creators = Map.of(
            "burger", new BurgerCreator(), "pizza", new PizzaCreator(), "salad", new SaladCreator());
    private MenuRepository() {}
    public static MenuRepository getInstance() { return INSTANCE; }
    Food createFood(String name) {
        FoodCreator creator = creators.get(name);
        if (creator == null) throw new IllegalArgumentException("Unknown food: " + name);
        return creator.create();
    }
}
