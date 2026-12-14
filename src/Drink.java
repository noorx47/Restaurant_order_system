public class Drink extends MenuItem {

    private int sizeMl;
    private boolean alcoholic;

    public Drink(int id, String name, double price, int sizeMl, boolean alcoholic) {
        super(id, name, price);
        this.sizeMl = sizeMl;
        this.alcoholic = alcoholic;
    }

    public int getSizeMl() {
        return sizeMl;
    }

    public boolean isAlcoholic() {
        return alcoholic;
    }

    @Override
    public String getCategory() {
        return "Drink";
    }

    @Override
    public String getDetails() {
        if (alcoholic) {
            return sizeMl + " ml, alcoholic (18+)";
        }
        return sizeMl + " ml";
    }

    @Override
    public String toFileString() {
        return "DRINK;" + getId() + ";" + getName() + ";" + getPrice() + ";" + sizeMl + ";" + alcoholic;
    }
}
