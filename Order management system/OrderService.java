import java.util.List;
import java.util.Optional;

public class OrderService {
    private final OrderRepository repository;
    private final IdempotencyStore idempotencyStore;
    private final EventPublisher eventPublisher;
    private long idSeq = 1L; // simple id generator for demo

    public OrderService(OrderRepository repository,
                        IdempotencyStore idempotencyStore,
                        EventPublisher eventPublisher) {
        this.repository = repository;
        this.idempotencyStore = idempotencyStore;
        this.eventPublisher = eventPublisher;
    }

    // create order with optional idempotencyKey
    public Order createOrder(long vendorId, long customerId, List<OrderItem> items, String idempotencyKey) {
        if (idempotencyKey != null && idempotencyStore.exists(idempotencyKey)) {
            throw new IllegalStateException("Duplicate request (idempotency key already used)");
        }

        long id = nextId();
        Order order = new Order(id, vendorId, customerId, items);
        repository.save(order);

        if (idempotencyKey != null) idempotencyStore.record(idempotencyKey);

        eventPublisher.publish("OrderCreated: " + order.getId());
        return order;
    }

    // transition operations
    public Order accept(long orderId) {
        Order o = load(orderId);
        o.applyAccept();
        repository.save(o);
        eventPublisher.publish("OrderAccepted: " + orderId);
        return o;
    }

    public Order pack(long orderId) {
        Order o = load(orderId);
        o.applyPack();
        repository.save(o);
        eventPublisher.publish("OrderPacked: " + orderId);
        return o;
    }

    public Order ship(long orderId) {
        Order o = load(orderId);
        o.applyShip();
        repository.save(o);
        eventPublisher.publish("OrderShipped: " + orderId);
        return o;
    }

    public Order deliver(long orderId) {
        Order o = load(orderId);
        o.applyDeliver();
        repository.save(o);
        eventPublisher.publish("OrderDelivered: " + orderId);
        return o;
    }

    public Order reject(long orderId) {
        Order o = load(orderId);
        o.applyReject();
        repository.save(o);
        eventPublisher.publish("OrderRejected: " + orderId);
        return o;
    }

    private Order load(long orderId) {
        return repository.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
    }

    private synchronized long nextId() { return idSeq++; }
}
