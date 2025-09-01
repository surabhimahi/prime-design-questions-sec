public class ShippedState implements OrderState {
    @Override public OrderStatus status() { return OrderStatus.SHIPPED; }

    @Override public void accept(Order order) { /* no-op */ }

    @Override public void pack(Order order) { /* no-op */ }

    @Override public void ship(Order order) { /* idempotent */ }

    @Override public void deliver(Order order) {
        order.setState(new DeliveredState());
    }

    @Override public void reject(Order order) {
        throw new InvalidOrderStateException("Cannot reject after shipped");
    }
}
