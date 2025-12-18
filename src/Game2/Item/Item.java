package Game2;

public class Item {
    private final String name;
    private final boolean isEdible;
    private final int nutritionalValue;

    public String getName() {
        return name;
    }

    public boolean isEdible() {
        return isEdible;
    }

    public int getNutritionalValue() {
        return nutritionalValue;
    }

    public Item(String name, boolean isEdible, int nutritionalValue){
        this.name = name;
        this.isEdible = isEdible;
        this.nutritionalValue = nutritionalValue;
    }
}
