import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class FileManager {

    private String menuFile = "menu.txt";
    private String ordersFile = "orders.txt";

    public void saveMenu(ArrayList<MenuItem> menu) {
        try {
            FileWriter writer = new FileWriter(menuFile);
            for (MenuItem item : menu) {
                writer.write(item.toFileString() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving the menu");
        }
    }

    public void saveOrders(ArrayList<Order> orders) {
        try {
            FileWriter writer = new FileWriter(ordersFile);
            for (Order order : orders) {
                writer.write(order.toFileString() + "\n");
            }
            writer.close();
        } catch (IOException e) {
            System.out.println("Error saving the orders");
        }
    }

    public ArrayList<MenuItem> loadMenu() {
        ArrayList<MenuItem> menu = new ArrayList<>();
        try {
            Scanner fileScanner = new Scanner(new File(menuFile));
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(";");

                String type = parts[0];
                int id = Integer.parseInt(parts[1]);
                String name = parts[2];
                double price = Double.parseDouble(parts[3]);

                if (type.equals("FOOD")) {
                    boolean veg = Boolean.parseBoolean(parts[4]);
                    int spice = Integer.parseInt(parts[5]);
                    menu.add(new Food(id, name, price, veg, spice));
                } else if (type.equals("DRINK")) {
                    int size = Integer.parseInt(parts[4]);
                    boolean alcohol = Boolean.parseBoolean(parts[5]);
                    menu.add(new Drink(id, name, price, size, alcohol));
                } else if (type.equals("DESSERT")) {
                    boolean nuts = Boolean.parseBoolean(parts[4]);
                    menu.add(new Dessert(id, name, price, nuts));
                }
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            // first time running, there is no file yet
        }
        return menu;
    }

    public ArrayList<Order> loadOrders(ArrayList<MenuItem> menu) {
        ArrayList<Order> orders = new ArrayList<>();
        try {
            Scanner fileScanner = new Scanner(new File(ordersFile));
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine();
                String[] parts = line.split(";");

                int orderId = Integer.parseInt(parts[0]);
                int table = Integer.parseInt(parts[1]);
                String status = parts[2];

                String waiter = "Unknown";
                if (parts.length > 4) {
                    waiter = parts[4];
                }
                Order order = new Order(orderId, table, waiter);

                // parts[3] looks like "1:2:14.5,5:1:4.5" (item id : quantity : price)
                if (parts.length > 3 && !parts[3].isEmpty()) {
                    String[] itemList = parts[3].split(",");
                    for (String itemText : itemList) {
                        String[] values = itemText.split(":");
                        int itemId = Integer.parseInt(values[0]);
                        int qty = Integer.parseInt(values[1]);
                        for (MenuItem item : menu) {
                            if (item.getId() == itemId) {
                                double price = item.getPrice();
                                if (values.length > 2) {
                                    price = Double.parseDouble(values[2]);
                                }
                                order.addItem(item, qty, price);
                            }
                        }
                    }
                }

                // set the status after adding items, because items can only be added when PENDING
                order.setStatus(status);
                orders.add(order);
            }
            fileScanner.close();
        } catch (FileNotFoundException e) {
            // first time running, there is no file yet
        }
        return orders;
    }
}
