package Game2.Player;

public class Player {
    private final String name;
    private int health;

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }


    public Player(String name, int health) {
        this.name = name;
        this.health = health;
    }

    public void takeDamage(int damage) {
        this.health = Math.max(0, this.health - damage);
    }


    public boolean isAlive() {
        return health > 0;
    }
}
