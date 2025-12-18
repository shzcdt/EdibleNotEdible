package Game2.Enums;

public enum WordDictionary {
    APPLE("Apple", 50, true),
    CARROT("Carrot", 30, true),
    STONE("Stone", 20, false),
    CHOCOLATE("Chocolate", 200, true),
    PAPER("Paper", 15, false),
    BANANA("Banana", 60, true),
    IRON("Iron", 30, false);

    private final String name;
    private final int nutritionalValue;
    private final boolean edible;

    WordDictionary(String name, int nutritionalValue, boolean edible) {
        this.name = name;
        this.nutritionalValue = nutritionalValue;
        this.edible = edible;
    }

    public String getName() {
        return name;
    }

    public int getNutritionalValue() {
        return nutritionalValue;
    }

    public boolean isEdible() {
        return edible;
    }
}
