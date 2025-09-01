public class RejectedState implements OrderState {
    @Override public OrderStatus status() { return OrderStatus.REJECTED; }

    @Override public void accept(Order order) {
        throw new InvalidOrderStateException("Cannot accept rejected order");
    }

    @Override public void pack(Order order) {
        throw new InvalidOrderStateException("Cannot pack rejected order");
    }

    @Override public void ship(Order order) {
        throw new InvalidOrderStateException("Cannot ship rejected order");
    }

    @Override public void deliver(Order order) {
        throw new InvalidOrderStateException("Cannot deliver rejected order");
    }

    @Override public void reject(Order order) { /* idempotent */ }
}
