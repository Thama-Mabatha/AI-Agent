public class PlayerAgent extends Agent {
    public PlayerAgent() {
        super();
    }

    public PlayerAgent(int hp, int stamina) {
        super(hp, stamina);
    }

    @Override
    public PlayerAgent copy() {
        return new PlayerAgent(this.getHp(), this.getStamina());
    }
}
