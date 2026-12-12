package edu.cpp.foodordering;

import java.math.BigDecimal;
import java.util.Map;

/** Strategy: interchangeable simulated payment behavior. */
interface PaymentStrategy {
    String pay(BigDecimal total);
}
final class CardPayment implements PaymentStrategy {
    public String pay(BigDecimal total) { return "Simulated card payment approved"; }
}
final class CashPayment implements PaymentStrategy {
    public String pay(BigDecimal total) { return "Cash payment selected"; }
}
final class PaymentService {
    private final Map<String, PaymentStrategy> strategies = Map.of(
            "card", new CardPayment(), "cash", new CashPayment());
    String pay(String method, BigDecimal total) {
        PaymentStrategy strategy = strategies.get(method);
        if (strategy == null) throw new IllegalArgumentException("Unknown payment: " + method);
        return strategy.pay(total);
    }
}
