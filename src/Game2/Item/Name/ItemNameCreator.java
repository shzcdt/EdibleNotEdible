package Game2.Item.Name;

public class ItemNameCreator {
    private final String name;
    private final String wrongName = "Wrong name";

    public String getName() {
        return name;
    }

    public ItemNameCreator(String name){
        ItemNameChecker itemNameChecker = new ItemNameChecker(name);
        if(itemNameChecker.isNameCorrect()){
            this.name = name;
        } else {
            this.name = wrongName;
        }
    }
}
