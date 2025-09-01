public class DeliveredState implements OrderState {
    @Override public OrderStatus status() { return OrderStatus.DELIVERED; }

    @Override public void accept(Order order) { /* no-op */ }

    @Override public void pack(Order order) { /* no-op */ }

    @Override public void ship(Order order) { /* no-op */ }

    @Override public void deliver(Order order) { /* idempotent */ }

    @Override public void reject(Order order) {
        throw new InvalidOrderStateException("Cannot reject delivered order");
    }
}
