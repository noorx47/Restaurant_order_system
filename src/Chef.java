public class Chef extends Employee {

    private String specialty;

    public Chef(int id, String name, String specialty) {
        super(id, name);
        this.specialty = specialty;
    }

    @Override
    public String getRole() {
        return "Chef";
    }

    @Override
    public String getDuties() {
        return "Cooks " + specialty + " dishes";
    }
}
