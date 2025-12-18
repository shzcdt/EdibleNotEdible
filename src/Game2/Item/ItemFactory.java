package Game2;

import Game2.Enums.WordDictionary;

public class ItemFactory {
    public Item createWord(String name, int nutritionalValue, boolean isEdible) {
        try{
            if (checkName(name) && checkNutritionalValue(nutritionalValue)) {
                return new Item(name, isEdible, nutritionalValue);
            }
            return null;
        } catch (Exception ex){
            return null;
        }
    }

    public Item createWord(WordDictionary word){
        return this.createWord(word.getName(), word.getNutritionalValue(), word.isEdible());
    }

    public boolean checkName(String name) {
        return name.length() <= 15 && !name.isEmpty();
    }

    public boolean checkNutritionalValue(int nutritionalValue) {
        return nutritionalValue > 0;
    }
}
