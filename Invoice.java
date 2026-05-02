public class Invoice implements Payable {
    private String productName;
    private int quantity;
    private int pricePerItem;

    public Invoice(String productName, int quantity, int pricePerItem) {
        this.productName = productName;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    public String getProductName() { return productName; }
    public int getQuantity() { return quantity; }
    public int getPricePerItem() { return pricePerItem; }

    @Override
    public int getPayableAmount() {
        return quantity * pricePerItem;
    }

    @Override
    public String toString() {
        return String.format("  - %-20s | Qty: %2d | @Rp%,d | Total: Rp%,d",
                productName, quantity, pricePerItem, getPayableAmount());
    }
}