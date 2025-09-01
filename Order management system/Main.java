import java.math.BigDecimal;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        // wire in-memory infrastructure
        OrderRepository repo = new InMemoryOrderRepository();
        IdempotencyStore idem = new InMemoryIdempotencyStore();
        EventPublisher events = new ConsoleEventPublisher();
        OrderService service = new OrderService(repo, idem, events);

        // prepare items
        OrderItem item1 = new OrderItem(101, "Kurti", 2, new BigDecimal("499.00"));
        OrderItem item2 = new OrderItem(202, "Dupatta", 1, new BigDecimal("199.00"));

        System.out.println("=== Create order (first attempt) ===");
        Order order = service.createOrder(11, 1001, Arrays.asList(item1, item2), "idem-key-123");
        System.out.println(order);

        System.out.println("\n=== Try create order with same idempotency key (should fail) ===");
        try {
            service.createOrder(11, 1001, Arrays.asList(item1), "idem-key-123");
        } catch (Exception ex) {
            System.out.println("Expected error: " + ex.getMessage());
        }

        System.out.println("\n=== Valid transitions: accept -> pack -> ship -> deliver ===");
        service.accept(order.getId());
        System.out.println("After accept: " + repo.findById(order.getId()).get());

        service.pack(order.getId());
        System.out.println("After pack: " + repo.findById(order.getId()).get());

        service.ship(order.getId());
        System.out.println("After ship: " + repo.findById(order.getId()).get());

        service.deliver(order.getId());
        System.out.println("After deliver: " + repo.findById(order.getId()).get());

        System.out.println("\n=== Try invalid transition: pack after delivered (should throw) ===");
        try {
            service.pack(order.getId());
        } catch (Exception ex) {
            System.out.println("Expected invalid transition error: " + ex.getMessage());
        }

        System.out.println("\n=== Create another order and reject from pending ===");
        Order o2 = service.createOrder(12, 2002, Arrays.asList(item1), null);
        System.out.println("New order: " + o2);
        service.reject(o2.getId());
        System.out.println("After reject: " + repo.findById(o2.getId()).get());
    }
}
