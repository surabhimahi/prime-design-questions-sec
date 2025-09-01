public class AcceptedState implements OrderState {
    @Override public OrderStatus status() { return OrderStatus.ACCEPTED; }

    @Override public void accept(Order order) { /* idempotent */ }

    @Override public void pack(Order order) {
        order.setState(new PackedState());
    }

    @Override public void ship(Order order) {
        throw new InvalidOrderStateException("Can't ship before packing");
    }

    @Override public void deliver(Order order) {
        throw new InvalidOrderStateException("Can't deliver before shipping");
    }

    @Override public void reject(Order order) {
        throw new InvalidOrderStateException("Cannot reject after accept");
    }
}
