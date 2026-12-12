package edu.cpp.foodordering;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

/** Facade: one simple entry point coordinates the ordering subsystems. */
public class OrderService {
    private final MenuRepository menu = MenuRepository.getInstance();
    private final PaymentService payments = new PaymentService();
    private final OrderRepository repository = new OrderRepository();
    private final OrderEvents events = new OrderEvents();
    private final NotificationObserver notifications = new NotificationObserver();
    private final AuditObserver audit = new AuditObserver();

    public OrderService() {
        events.subscribe(notifications);
        events.subscribe(audit);
    }

    public record Order(int id, String food, List<String> toppings,
                        String payment, BigDecimal total, String status,
                        String notification) { }

    public Order placeOrder(String food, List<String> toppings, String payment) {
        String item = normalize(food);
        Food product = menu.createFood(item);
        int id = repository.nextId();
        OrderBuilder builder = new OrderBuilder(id, product.name());
        for (String topping : toppings) {
            String extra = normalize(topping);
            product = ToppingDecorator.apply(product, extra);
            builder.addTopping(extra);
        }
        String method = normalize(payment);
        BigDecimal total = product.price();
        String receipt = payments.pay(method, total);
        Order order = builder.payment(method).total(total)
                .notification(NotificationObserver.format(id, receipt)).build();
        repository.save(order);
        events.publish(order);
        return order;
    }

    public List<Order> getOrders() { return repository.all(); }
    public List<String> getNotifications() { return notifications.delivered(); }
    public List<Integer> getConfirmedIds() { return audit.confirmedIds(); }
    private String normalize(String input) {
        if (input == null) throw new IllegalArgumentException("Input cannot be null");
        return input.trim().toLowerCase(Locale.ROOT);
    }
}
