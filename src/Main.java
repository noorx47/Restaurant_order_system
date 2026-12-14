import java.util.Scanner;

public class Main {

    static Scanner input = new Scanner(System.in);
    static Restaurant restaurant = new Restaurant("Spice Route Berlin");

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   Welcome to " + restaurant.getName());
        System.out.println("   Restaurant Order System");
        System.out.println("=========================================");

        int choice = -1;
        while (choice != 0) {
            System.out.println();
            System.out.println("------------ MAIN MENU ------------");
            System.out.println("1. Show menu");
            System.out.println("2. Create new order");
            System.out.println("3. Add item to order");
            System.out.println("4. Show all orders");
            System.out.println("5. Print bill");
            System.out.println("6. Update order status");
            System.out.println("7. Cancel order");
            System.out.println("8. Add new item to menu");
            System.out.println("9. Change item price");
            System.out.println("10. Remove item from menu");
            System.out.println("11. Show staff");
            System.out.println("12. Sales report");
            System.out.println("0. Exit");
            choice = readNumber("Enter your choice: ");

            switch (choice) {
                case 1:
                    showMenu();
                    break;
                case 2:
                    createOrder();
                    break;
                case 3:
                    addItemToOrder();
                    break;
                case 4:
                    showOrders();
                    break;
                case 5:
                    printBill();
                    break;
                case 6:
                    updateStatus();
                    break;
                case 7:
                    cancelOrder();
                    break;
                case 8:
                    addMenuItem();
                    break;
                case 9:
                    changePrice();
                    break;
                case 10:
                    removeMenuItem();
                    break;
                case 11:
                    showStaff();
                    break;
                case 12:
                    salesReport();
                    break;
                case 0:
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Wrong choice, please try again");
            }

            if (choice != 0) {
                System.out.println();
                System.out.print("Press Enter to go back to the main menu...");
                input.nextLine();
            }
        }
    }

    static void showMenu() {
        System.out.println();
        System.out.println("ID   TYPE      NAME                    PRICE        DETAILS");
        System.out.println("---------------------------------------------------------------------");
        for (MenuItem item : restaurant.getMenu()) {
            item.display();
        }
    }

    static void createOrder() {
        int table = readNumber("Enter table number: ");
        if (table <= 0) {
            System.out.println("Table number must be more than 0");
            return;
        }
        System.out.println("Waiters:");
        for (Employee employee : restaurant.getStaff()) {
            if (employee instanceof Waiter) {
                employee.display();
            }
        }
        int waiterId = readNumber("Enter waiter id: ");
        Employee waiter = restaurant.findEmployee(waiterId);
        if (waiter == null || !(waiter instanceof Waiter)) {
            System.out.println("That is not a waiter");
            return;
        }

        Order order = restaurant.createOrder(table, waiter.getName());
        System.out.println("New order created with id " + order.getOrderId() + ", waiter: " + waiter.getName());
    }

    static void addItemToOrder() {
        int orderId = readNumber("Enter order id: ");
        Order order = restaurant.findOrder(orderId);
        if (order == null) {
            System.out.println("Order not found");
            return;
        }

        showMenu();
        int itemId = readNumber("Enter item id: ");
        MenuItem item = restaurant.findMenuItem(itemId);
        if (item == null) {
            System.out.println("Item not found");
            return;
        }

        int quantity = readNumber("Enter quantity: ");
        if (quantity <= 0) {
            System.out.println("Quantity must be at least 1");
            return;
        }

        if (item instanceof Drink) {
            Drink drink = (Drink) item;
            if (drink.isAlcoholic()) {
                int age = readNumber("This drink has alcohol. Customer's age: ");
                if (age < 18) {
                    System.out.println("Sorry, alcohol can only be served to people 18 or older");
                    return;
                }
            }
        }

        if (order.addItem(item, quantity, item.getPrice())) {
            restaurant.saveData();
            System.out.println("Added " + quantity + " x " + item.getName());
        }
    }

    static void showOrders() {
        if (restaurant.getOrders().size() == 0) {
            System.out.println("No orders yet");
            return;
        }
        for (Order order : restaurant.getOrders()) {
            order.displayShort();
        }
    }

    static void printBill() {
        int orderId = readNumber("Enter order id: ");
        Order order = restaurant.findOrder(orderId);
        if (order == null) {
            System.out.println("Order not found");
        } else {
            order.printBill();
        }
    }

    static void updateStatus() {
        int orderId = readNumber("Enter order id: ");
        Order order = restaurant.findOrder(orderId);
        if (order == null) {
            System.out.println("Order not found");
            return;
        }
        order.nextStatus();
        restaurant.saveData();
        System.out.println("Order " + orderId + " status: " + order.getStatus());
    }

    static void cancelOrder() {
        int orderId = readNumber("Enter order id: ");
        Order order = restaurant.findOrder(orderId);
        if (order == null) {
            System.out.println("Order not found");
            return;
        }
        if (order.cancel()) {
            restaurant.saveData();
            System.out.println("Order " + orderId + " is cancelled");
        }
    }

    static void changePrice() {
        showMenu();
        int itemId = readNumber("Enter item id: ");
        MenuItem item = restaurant.findMenuItem(itemId);
        if (item == null) {
            System.out.println("Item not found");
            return;
        }
        double newPrice = readPrice("New price for " + item.getName() + ": ");
        if (newPrice <= 0) {
            System.out.println("Price must be more than 0");
            return;
        }
        item.setPrice(newPrice);
        restaurant.saveData();
        System.out.printf("%s now costs %.2f EUR%n", item.getName(), item.getPrice());
    }

    static void removeMenuItem() {
        showMenu();
        int itemId = readNumber("Enter item id to remove: ");
        if (restaurant.removeMenuItem(itemId)) {
            System.out.println("Item removed");
        }
    }

    static void showStaff() {
        System.out.println();
        System.out.println("ID   ROLE     NAME         DUTIES");
        System.out.println("-----------------------------------------------------------");
        for (Employee employee : restaurant.getStaff()) {
            employee.display();
        }
    }

    static void addMenuItem() {
        System.out.println("1 = Food, 2 = Drink, 3 = Dessert");
        int type = readNumber("Choose type: ");

        System.out.print("Enter name: ");
        String name = input.nextLine();
        if (name.isEmpty() || name.contains(";")) {
            System.out.println("Invalid name");
            return;
        }

        double price = readPrice("Enter price: ");
        if (price <= 0) {
            System.out.println("Price must be more than 0");
            return;
        }

        int id = restaurant.getNextMenuId();
        MenuItem newItem;

        if (type == 1) {
            boolean veg = readYesNo("Is it vegetarian? (y/n): ");
            int spice = readNumber("Spice level (0-3): ");
            if (spice < 0 || spice > 3) {
                System.out.println("Spice level must be between 0 and 3");
                return;
            }
            newItem = new Food(id, name, price, veg, spice);
        } else if (type == 2) {
            int size = readNumber("Size in ml: ");
            boolean alcohol = readYesNo("Is it alcoholic? (y/n): ");
            newItem = new Drink(id, name, price, size, alcohol);
        } else if (type == 3) {
            boolean nuts = readYesNo("Does it have nuts? (y/n): ");
            newItem = new Dessert(id, name, price, nuts);
        } else {
            System.out.println("Wrong type");
            return;
        }

        restaurant.addMenuItem(newItem);
        System.out.println("Item added:");
        newItem.display();
    }

    static void salesReport() {
        int paid = 0;
        int cancelled = 0;
        for (Order order : restaurant.getOrders()) {
            if (order.getStatus().equals("PAID")) {
                paid++;
            } else if (order.getStatus().equals("CANCELLED")) {
                cancelled++;
            }
        }
        int open = restaurant.getOrders().size() - paid - cancelled;

        System.out.println();
        System.out.println("---------- SALES REPORT ----------");
        System.out.println("Total orders: " + restaurant.getOrders().size());
        System.out.println("Paid orders: " + paid);
        System.out.println("Open orders: " + open);
        System.out.println("Cancelled orders: " + cancelled);
        System.out.printf("Total sales: %.2f EUR%n", restaurant.getTotalSales());
        System.out.println();
        System.out.println("Sales by waiter:");
        for (Employee employee : restaurant.getStaff()) {
            if (employee instanceof Waiter) {
                System.out.printf("  %-10s %.2f EUR%n", employee.getName(), restaurant.getSalesByWaiter(employee.getName()));
            }
        }
    }

    static int readNumber(String message) {
        while (true) {
            System.out.print(message);
            String text = input.nextLine();
            try {
                return Integer.parseInt(text.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number");
            }
        }
    }

    static double readPrice(String message) {
        while (true) {
            System.out.print(message);
            String text = input.nextLine().replace(",", ".");
            try {
                return Double.parseDouble(text.trim());
            } catch (NumberFormatException e) {
                System.out.println("Please enter a price like 9.50");
            }
        }
    }

    static boolean readYesNo(String message) {
        while (true) {
            System.out.print(message);
            String answer = input.nextLine().trim();
            if (answer.equalsIgnoreCase("y")) {
                return true;
            } else if (answer.equalsIgnoreCase("n")) {
                return false;
            }
            System.out.println("Please type y or n");
        }
    }
}
