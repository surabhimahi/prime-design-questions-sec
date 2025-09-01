import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Order {
    private final long id;
    private final long vendorId;
    private final long customerId;
    private final List<OrderItem> items = new ArrayList<>();
    private OrderState state;
    private final BigDecimal total;

    public Order(long id, long vendorId, long customerId, List<OrderItem> items) {
        this.id = id;
        this.vendorId = vendorId;
        this.customerId = customerId;
        if (items != null) this.items.addAll(items);
        this.state = new PendingState();
        this.total = calculateTotal();
    }

    private BigDecimal calculateTotal() {
        return items.stream()
                .map(i -> i.getPrice().multiply(BigDecimal.valueOf(i.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public long getId() { return id; }
    public long getVendorId() { return vendorId; }
    public long getCustomerId() { return customerId; }
    public OrderStatus getStatus() { return state.status(); }
    public BigDecimal getTotal() { return total; }
    public List<OrderItem> getItems() { return new ArrayList<>(items); }

    // Domain behaviors delegate to state
    public void applyAccept() { state.accept(this); }
    public void applyPack()   { state.pack(this); }
    public void applyShip()   { state.ship(this); }
    public void applyDeliver(){ state.deliver(this); }
    public void applyReject() { state.reject(this); }

    // package-private setter used by states
    void setState(OrderState newState) {
        this.state = Objects.requireNonNull(newState);
    }

    // for debugging
    @Override
    public String toString() {
        return "Order{" +
                "id=" + id +
                ", vendorId=" + vendorId +
                ", customerId=" + customerId +
                ", status=" + getStatus() +
                ", total=" + total +
                ", items=" + items.size() +
                '}';
    }
}
