package Game2.Item.Name;

public class ItemNameChecker {
    private final boolean itemCorrect;
    private final boolean Correct = true;
    private final boolean wrong = false;

    public boolean isNameCorrect() {
        return itemCorrect;
    }

    public ItemNameChecker(String name) {
        if(name.length() <= 15 && !name.isEmpty()){
            itemCorrect = Correct;
        } else {
            itemCorrect = wrong;
        }
    }
}
