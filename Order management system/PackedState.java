public class PackedState implements OrderState {
    @Override public OrderStatus status() { return OrderStatus.PACKED; }

    @Override public void accept(Order order) { /* no-op */ }

    @Override public void pack(Order order) { /* idempotent */ }

    @Override public void ship(Order order) {
        order.setState(new ShippedState());
    }

    @Override public void deliver(Order order) {
        throw new InvalidOrderStateException("Can't deliver before shipping");
    }

    @Override public void reject(Order order) {
        throw new InvalidOrderStateException("Cannot reject after packing");
    }
}
