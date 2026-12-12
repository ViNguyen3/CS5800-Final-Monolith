package edu.cpp.foodordering;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class OrderServiceTest {
    @Test void calculatesPriceWithToppings() {
        var order = new OrderService().placeOrder("burger", List.of("cheese", "bacon"), "card");
        assertEquals(new BigDecimal("10.50"), order.total());
    }

    @Test void rejectsUnknownFood() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderService().placeOrder("unknown", List.of(), "card"));
    }

    @Test void rejectsUnknownTopping() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderService().placeOrder("pizza", List.of("unknown"), "card"));
    }

    @Test void rejectsInvalidPaymentWithoutSavingOrder() {
        var service = new OrderService();
        assertThrows(IllegalArgumentException.class,
                () -> service.placeOrder("pizza", List.of(), "unknown"));
        assertTrue(service.getOrders().isEmpty());
    }
}
