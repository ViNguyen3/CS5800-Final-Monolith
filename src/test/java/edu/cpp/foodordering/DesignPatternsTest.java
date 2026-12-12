package edu.cpp.foodordering;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DesignPatternsTest {
    @Test void singletonMenuIsShared() {
        assertSame(MenuRepository.getInstance(), MenuRepository.getInstance());
    }
    @Test void factoryMethodsCreateCorrectProducts() {
        assertEquals("burger", new BurgerCreator().create().name());
        assertEquals(new BigDecimal("10.00"), new PizzaCreator().create().price());
        assertEquals("salad", new SaladCreator().create().name());
    }
    @Test void decoratorsComposePrices() {
        Food food = new BaconDecorator(new CheeseDecorator(new BurgerCreator().create()));
        assertEquals(new BigDecimal("10.50"), food.price());
    }
    @Test void builderMakesImmutableToppingList() {
        var builder = new OrderBuilder(1, "salad").addTopping("cheese")
                .payment("cash").total(new BigDecimal("8.00")).notification("confirmed");
        var order = builder.build();
        builder.addTopping("bacon");
        assertEquals(List.of("cheese"), order.toppings());
        assertThrows(UnsupportedOperationException.class, () -> order.toppings().add("bacon"));
    }
    @Test void strategiesProduceDifferentReceipts() {
        var payment = new PaymentService();
        assertEquals("Cash payment selected", payment.pay("cash", BigDecimal.ONE));
        assertEquals("Simulated card payment approved", payment.pay("card", BigDecimal.ONE));
    }
    @Test void observersReceiveOnlyConfirmedOrders() {
        var service = new OrderService();
        assertThrows(IllegalArgumentException.class, () -> service.placeOrder("pizza", List.of(), "bad"));
        assertTrue(service.getNotifications().isEmpty());
        assertTrue(service.getConfirmedIds().isEmpty());
        var order = service.placeOrder("pizza", List.of(), "cash");
        assertEquals(List.of(order.notification()), service.getNotifications());
        assertEquals(List.of(1), service.getConfirmedIds());
        assertEquals(List.of(order), service.getOrders());
    }
    @Test void facadeNormalizesInputsAndKeepsOrdersSessionLocal() {
        var service = new OrderService();
        var order = service.placeOrder(" SALAD ", List.of(" CHEESE "), " CASH ");
        assertEquals(new BigDecimal("8.00"), order.total());
        assertEquals(List.of("cheese"), order.toppings());
        assertTrue(new OrderService().getOrders().isEmpty());
    }
}
