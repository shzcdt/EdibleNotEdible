package Game2;

import java.util.List;
import java.util.Random;

public class ItemService implements WordProvider {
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

    @Override
    public Item getRandomWord() {
        return itemPool.get(random.nextInt(itemPool.size()));
    }
}
