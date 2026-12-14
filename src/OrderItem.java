public class OrderItem {

    private MenuItem item;
    private int quantity;
    private double price;

    // the price is saved here so old bills don't change if the menu price changes later
    public OrderItem(MenuItem item, int quantity, double price) {
        this.item = item;
        this.quantity = quantity;
        this.price = price;
    }

    public MenuItem getItem() {
        return item;
    }

    public int getQuantity() {
        return quantity;
    }

    public double getPrice() {
        return price;
    }

    public void addQuantity(int amount) {
        quantity = quantity + amount;
    }

    public double getTotal() {
        return price * quantity;
    }
}
