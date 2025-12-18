package Game2.Item;

import Game2.Enums.ItemDictionary;
import Game2.Item.Name.ItemNameCreator;
import Game2.Item.NutritionalValue.ItemNutValueCreator;

import java.util.ArrayList;
import java.util.List;
import Game2.Enums.ItemDictionary;

public class ItemFactory {
    private final List<Item> items = new ArrayList<>();
    private final int WrongNutVal = -1;
    private final String WrongName = "Wrong name";

    public List<Item> getItems() {
        return items;
    }

    public ItemFactory(){
        for (ItemDictionary word : ItemDictionary.values()) {
            ItemNameCreator itemNameCreator = new ItemNameCreator(word.getName());
            ItemNutValueCreator itemNutValueCreator = new ItemNutValueCreator(word.getNutritionalValue());

            String itemName = itemNameCreator.getName();
            int nutritionalValue = itemNutValueCreator.getNutritionalValue();

            if (!(itemName == WrongName) && !(nutritionalValue == WrongNutVal)){
                items.add(new Item(itemName, word.isEdible(), nutritionalValue));
            }
        }
    }
}
