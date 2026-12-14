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
                Order order = new Order(orderId, table);

                // parts[3] looks like "1:2,5:1" (item id : quantity)
                if (parts.length > 3) {
                    String[] itemList = parts[3].split(",");
                    for (String itemText : itemList) {
                        String[] idAndQty = itemText.split(":");
                        int itemId = Integer.parseInt(idAndQty[0]);
                        int qty = Integer.parseInt(idAndQty[1]);
                        for (MenuItem item : menu) {
                            if (item.getId() == itemId) {
                                order.addItem(item, qty);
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
