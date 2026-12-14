public class Food extends MenuItem {

    private boolean vegetarian;
    private int spiceLevel;

    public Food(int id, String name, double price, boolean vegetarian, int spiceLevel) {
        super(id, name, price);
        this.vegetarian = vegetarian;
        this.spiceLevel = spiceLevel;
    }

    public boolean isVegetarian() {
        return vegetarian;
    }

    public int getSpiceLevel() {
        return spiceLevel;
    }

    @Override
    public String getCategory() {
        return "Food";
    }

    @Override
    public String getDetails() {
        String text;
        if (vegetarian) {
            text = "Veg";
        } else {
            text = "Non-veg";
        }
        return text + ", spice " + spiceLevel + "/3";
    }

    @Override
    public String toFileString() {
        return "FOOD;" + getId() + ";" + getName() + ";" + getPrice() + ";" + vegetarian + ";" + spiceLevel;
    }
}
