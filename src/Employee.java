public abstract class Employee {

    private int id;
    private String name;

    public Employee(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public abstract String getRole();

    public abstract String getDuties();

    public void display() {
        System.out.printf("%-4d %-8s %-12s %s%n", id, getRole(), name, getDuties());
    }
}
