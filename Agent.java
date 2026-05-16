public abstract class Agent {
    private int hp;
    private int stamina;

    /**
     * Default constructor initializes Agent with exactly 100 HP and 100 Stamina.
     */
    public Agent() {
        this.hp = 100;
        this.stamina = 100;
    }

    /**
     * Parameterized constructor for state simulation (copying).
     */
    public Agent(int hp, int stamina) {
        this.hp = hp;
        this.stamina = stamina;
    }

    public int getHp() {
        return hp;
    }

    public void setHp(int hp) {
        this.hp = Math.max(0, hp);
    }

    public int getStamina() {
        return stamina;
    }

    public void setStamina(int stamina) {
        this.stamina = Math.min(100, Math.max(0, stamina));
    }

    /**
     * Abstract method to facilitate deep copying of agents during state simulation.
     */
    public abstract Agent copy();
}
