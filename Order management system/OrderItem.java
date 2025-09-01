import java.math.BigDecimal;

public class OrderItem {
    private final long productId;
    private final String name;
    private final int quantity;
    private final BigDecimal price;

    public OrderItem(long productId, String name, int quantity, BigDecimal price) {
        this.productId = productId;
        this.name = name;
        this.quantity = quantity;
        this.price = price;
    }

    public long getProductId() { return productId; }
    public String getName() { return name; }
    public int getQuantity() { return quantity; }
    public BigDecimal getPrice() { return price; }
}
