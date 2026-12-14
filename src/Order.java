import java.util.ArrayList;

public class Order implements Saveable {

    private int orderId;
    private int tableNumber;
    private String status;
    private ArrayList<OrderItem> items;

    public Order(int orderId, int tableNumber) {
        this.orderId = orderId;
        this.tableNumber = tableNumber;
        this.status = "PENDING";
        this.items = new ArrayList<>();
    }

    public int getOrderId() {
        return orderId;
    }

    public int getTableNumber() {
        return tableNumber;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public ArrayList<OrderItem> getItems() {
        return items;
    }

    public boolean addItem(MenuItem menuItem, int quantity) {
        if (!status.equals("PENDING")) {
            System.out.println("You can only add items when the order is PENDING");
            return false;
        }

        // if the item is already in the order, just add to the quantity
        for (OrderItem orderItem : items) {
            if (orderItem.getItem().getId() == menuItem.getId()) {
                orderItem.addQuantity(quantity);
                return true;
            }
        }

        items.add(new OrderItem(menuItem, quantity));
        return true;
    }

    public double getSubtotal() {
        double subtotal = 0;
        for (OrderItem orderItem : items) {
            subtotal = subtotal + orderItem.getTotal();
        }
        return subtotal;
    }

    public double getVat() {
        return getSubtotal() * 0.19;
    }

    public double getTotal() {
        return getSubtotal() + getVat();
    }

    public void nextStatus() {
        if (items.size() == 0) {
            System.out.println("Order is empty, add some items first");
        } else if (status.equals("PENDING")) {
            status = "PREPARING";
        } else if (status.equals("PREPARING")) {
            status = "SERVED";
        } else if (status.equals("SERVED")) {
            status = "PAID";
        } else {
            System.out.println("This order is already paid");
        }
    }

    public void printBill() {
        System.out.println("========================================");
        System.out.println("  Order #" + orderId + "   Table " + tableNumber + "   [" + status + "]");
        System.out.println("----------------------------------------");
        for (OrderItem orderItem : items) {
            System.out.printf("  %2d x %-22s %7.2f EUR%n",
                    orderItem.getQuantity(), orderItem.getItem().getName(), orderItem.getTotal());
        }
        System.out.println("----------------------------------------");
        System.out.printf("  Subtotal                    %7.2f EUR%n", getSubtotal());
        System.out.printf("  VAT 19%%                     %7.2f EUR%n", getVat());
        System.out.printf("  TOTAL                       %7.2f EUR%n", getTotal());
        System.out.println("========================================");
    }

    public void displayShort() {
        System.out.printf("Order #%d   Table %d   %-10s %d item(s)   %.2f EUR%n",
                orderId, tableNumber, status, items.size(), getTotal());
    }

    // example line: 1001;5;PAID;1:2,5:1
    @Override
    public String toFileString() {
        String line = orderId + ";" + tableNumber + ";" + status + ";";
        for (int i = 0; i < items.size(); i++) {
            line = line + items.get(i).getItem().getId() + ":" + items.get(i).getQuantity();
            if (i < items.size() - 1) {
                line = line + ",";
            }
        }
        return line;
    }
}
