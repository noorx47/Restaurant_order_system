import java.util.ArrayList;

public class Order implements Saveable {

    private int orderId;
    private int tableNumber;
    private String waiterName;
    private String status;
    private ArrayList<OrderItem> items;

    public Order(int orderId, int tableNumber, String waiterName) {
        this.orderId = orderId;
        this.tableNumber = tableNumber;
        this.waiterName = waiterName;
        this.status = "PENDING";
        this.items = new ArrayList<>();
    }

    public int getOrderId() {
        return orderId;
    }

    public String getWaiterName() {
        return waiterName;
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

    public boolean addItem(MenuItem menuItem, int quantity, double price) {
        if (!status.equals("PENDING")) {
            System.out.println("You can only add items when the order is PENDING");
            return false;
        }

        for (OrderItem orderItem : items) {
            if (orderItem.getItem().getId() == menuItem.getId()) {
                orderItem.addQuantity(quantity);
                return true;
            }
        }

        items.add(new OrderItem(menuItem, quantity, price));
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
        if (status.equals("CANCELLED")) {
            System.out.println("This order is cancelled");
        } else if (items.size() == 0) {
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

    public boolean cancel() {
        if (status.equals("PAID")) {
            System.out.println("A paid order cannot be cancelled");
            return false;
        }
        if (status.equals("CANCELLED")) {
            System.out.println("This order is already cancelled");
            return false;
        }
        status = "CANCELLED";
        return true;
    }

    public void printBill() {
        System.out.println("========================================");
        System.out.println("  Order #" + orderId + "   Table " + tableNumber + "   [" + status + "]");
        System.out.println("  Waiter: " + waiterName);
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
        System.out.printf("Order #%d   Table %-3d %-8s %-10s %d item(s)   %.2f EUR%n",
                orderId, tableNumber, waiterName, status, items.size(), getTotal());
    }

    // example line: 1001;5;PAID;1:2:14.5,5:1:4.5;Anna
    @Override
    public String toFileString() {
        String line = orderId + ";" + tableNumber + ";" + status + ";";
        for (int i = 0; i < items.size(); i++) {
            OrderItem orderItem = items.get(i);
            line = line + orderItem.getItem().getId() + ":" + orderItem.getQuantity() + ":" + orderItem.getPrice();
            if (i < items.size() - 1) {
                line = line + ",";
            }
        }
        line = line + ";" + waiterName;
        return line;
    }
}
