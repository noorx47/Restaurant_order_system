public abstract class MenuItem implements Saveable {

    private int id;
    private String name;
    private double price;

    public MenuItem(int id, String name, double price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        if (price > 0) {
            this.price = price;
        } else {
            System.out.println("Price must be more than 0");
        }
    }

    public abstract String getCategory();

    public abstract String getDetails();

    public void display() {
        System.out.printf("%-4d %-9s %-22s %6.2f EUR   %s%n", id, getCategory(), name, price, getDetails());
    }
}
