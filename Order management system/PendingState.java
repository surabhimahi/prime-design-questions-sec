public class PendingState implements OrderState {
    @Override public OrderStatus status() { return OrderStatus.PENDING; }

    @Override public void accept(Order order) {
        order.setState(new AcceptedState());
    }

    @Override public void pack(Order order) {
        throw new InvalidOrderStateException("Cannot pack a PENDING order");
    }

    @Override public void ship(Order order) {
        throw new InvalidOrderStateException("Cannot ship a PENDING order");
    }

    @Override public void deliver(Order order) {
        throw new InvalidOrderStateException("Cannot deliver a PENDING order");
    }

    @Override public void reject(Order order) {
        order.setState(new RejectedState());
    }
}
