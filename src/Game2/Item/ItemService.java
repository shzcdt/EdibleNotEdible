package Game2.Item;

import java.util.List;
import java.util.Random;

public class ItemService{
    private final List<Item> itemPool;
    private final Random random;

    public List<Item> getWordPool() {
        return itemPool;
    }

    public ItemService(List<Item> initialItems){
        this.itemPool = initialItems;
        this.random = new Random();

        if (itemPool.isEmpty()){
            throw new IllegalArgumentException("Word pool cannot be empty");
        }
    }

    public Item getRandomWord() {
        return itemPool.get(random.nextInt(itemPool.size()));
    }
}
