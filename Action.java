public class Action {
    private final String name;
    private final int damage;
    private final int staminaCost;

    public Action(String name, int damage, int staminaCost) {
        this.name = name;
        this.damage = damage;
        this.staminaCost = staminaCost;
    }

    public String getName() {
        return name;
    }

    public int getDamage() {
        return damage;
    }

    public int getStaminaCost() {
        return staminaCost;
    }

    @Override
    public String toString() {
        return name + " (Dmg: " + damage + ", Cost: " + staminaCost + ")";
    }
}
