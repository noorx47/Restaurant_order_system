import java.util.ArrayList;

public class Restaurant {

    private String name;
    private ArrayList<MenuItem> menu;
    private ArrayList<Order> orders;
    private ArrayList<Employee> staff;
    private FileManager fileManager;

    public Restaurant(String name) {
        this.name = name;
        this.fileManager = new FileManager();
        this.menu = fileManager.loadMenu();
        this.orders = new ArrayList<>();
        this.staff = new ArrayList<>();

        if (menu.size() == 0) {
            addStartingMenu();
        }
        // load orders after the menu is ready, because orders need the menu items
        this.orders = fileManager.loadOrders(menu);
        addStaff();
    }

    public String getName() {
        return name;
    }

    public ArrayList<MenuItem> getMenu() {
        return menu;
    }

    public ArrayList<Order> getOrders() {
        return orders;
    }

    public ArrayList<Employee> getStaff() {
        return staff;
    }

    public MenuItem findMenuItem(int id) {
        for (MenuItem item : menu) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public Order findOrder(int orderId) {
        for (Order order : orders) {
            if (order.getOrderId() == orderId) {
                return order;
            }
        }
        return null;
    }

    public Employee findEmployee(int id) {
        for (Employee employee : staff) {
            if (employee.getId() == id) {
                return employee;
            }
        }
        return null;
    }

    public void addMenuItem(MenuItem item) {
        menu.add(item);
        saveData();
    }

    public boolean removeMenuItem(int id) {
        MenuItem item = findMenuItem(id);
        if (item == null) {
            System.out.println("Item not found");
            return false;
        }

        // old orders still need this item to show their bill
        for (Order order : orders) {
            for (OrderItem orderItem : order.getItems()) {
                if (orderItem.getItem().getId() == id) {
                    System.out.println("This item is used in order #" + order.getOrderId() + ", it cannot be removed");
                    return false;
                }
            }
        }

        menu.remove(item);
        saveData();
        return true;
    }

    public int getNextMenuId() {
        int biggest = 0;
        for (MenuItem item : menu) {
            if (item.getId() > biggest) {
                biggest = item.getId();
            }
        }
        return biggest + 1;
    }

    public Order createOrder(int tableNumber, String waiterName) {
        int newId = 1001;
        for (Order order : orders) {
            if (order.getOrderId() >= newId) {
                newId = order.getOrderId() + 1;
            }
        }
        Order order = new Order(newId, tableNumber, waiterName);
        orders.add(order);
        saveData();
        return order;
    }

    public double getTotalSales() {
        double total = 0;
        for (Order order : orders) {
            if (order.getStatus().equals("PAID")) {
                total = total + order.getTotal();
            }
        }
        return total;
    }

    public double getSalesByWaiter(String waiterName) {
        double total = 0;
        for (Order order : orders) {
            if (order.getStatus().equals("PAID") && order.getWaiterName().equals(waiterName)) {
                total = total + order.getTotal();
            }
        }
        return total;
    }

    public void saveData() {
        fileManager.saveMenu(menu);
        fileManager.saveOrders(orders);
    }

    private void addStaff() {
        staff.add(new Waiter(1, "Anna", "Terrace"));
        staff.add(new Waiter(2, "Lukas", "Main hall"));
        staff.add(new Chef(3, "Rajesh", "North Indian"));
        staff.add(new Chef(4, "Mei", "Dessert"));
    }

    private void addStartingMenu() {
        menu.add(new Food(1, "Butter Chicken", 14.50, false, 1));
        menu.add(new Food(2, "Paneer Tikka Masala", 13.00, true, 2));
        menu.add(new Food(3, "Dal Makhani", 10.50, true, 1));
        menu.add(new Food(4, "Garlic Naan", 3.50, true, 0));
        menu.add(new Drink(5, "Mango Lassi", 4.50, 300, false));
        menu.add(new Drink(6, "Masala Chai", 3.00, 250, false));
        menu.add(new Drink(7, "Kingfisher Beer", 5.00, 330, true));
        menu.add(new Dessert(8, "Gulab Jamun", 5.00, false));
        menu.add(new Dessert(9, "Pistachio Kulfi", 5.50, true));
        fileManager.saveMenu(menu);
    }
}
