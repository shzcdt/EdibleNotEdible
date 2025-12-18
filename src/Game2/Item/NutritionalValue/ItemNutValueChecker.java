package Game2.Item.NutritionalValue;

public class ItemNutValueChecker {
    private final boolean itemCorrect;
    private final boolean correct = true;
    private final boolean wrong = false;

    public boolean isNutValueCorrect() {
        return itemCorrect;
    }

    public ItemNutValueChecker(int nutritionalValue) {
        if(nutritionalValue > 0){
            itemCorrect = correct;
        } else {
            itemCorrect = wrong;
        }
    }
}
