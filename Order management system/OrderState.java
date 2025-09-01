public interface OrderState {
    OrderStatus status();
    void accept(Order order);
    void pack(Order order);
    void ship(Order order);
    void deliver(Order order);
    void reject(Order order);
}
