package Game2.Item.NutritionalValue;

public class ItemNutValueCreator {
    private int nutritionalValue;
    private final int wrongNutVal = -1;

    public int getNutritionalValue() {
        return nutritionalValue;
    }

    public ItemNutValueCreator(int nutritionalValue){
        ItemNutValueChecker itemNutValueChecker = new ItemNutValueChecker(nutritionalValue);
        if(itemNutValueChecker.isNutValueCorrect()){
            this.nutritionalValue = nutritionalValue;
        } else {
            this.nutritionalValue = wrongNutVal;
        }
    }
}
