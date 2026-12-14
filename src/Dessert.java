public class Dessert extends MenuItem {

    private boolean hasNuts;

    public Dessert(int id, String name, double price, boolean hasNuts) {
        super(id, name, price);
        this.hasNuts = hasNuts;
    }

    public boolean hasNuts() {
        return hasNuts;
    }

    @Override
    public String getCategory() {
        return "Dessert";
    }

    @Override
    public String getDetails() {
        if (hasNuts) {
            return "Contains nuts";
        }
        return "Nut free";
    }

    @Override
    public String toFileString() {
        return "DESSERT;" + getId() + ";" + getName() + ";" + getPrice() + ";" + hasNuts;
    }
}
