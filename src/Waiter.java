public class Waiter extends Employee {

    private String section;

    public Waiter(int id, String name, String section) {
        super(id, name);
        this.section = section;
    }

    @Override
    public String getRole() {
        return "Waiter";
    }

    @Override
    public String getDuties() {
        return "Takes orders in the " + section + " section";
    }
}
