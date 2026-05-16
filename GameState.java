import java.util.ArrayList;
import java.util.List;

public class GameState {
    private PlayerAgent player;
    private BossAgent boss;
    private boolean isGameOver;

    public GameState(PlayerAgent player, BossAgent boss) {
        this.player = player;
        this.boss = boss;
        this.isGameOver = checkTerminal();
    }

    /**
     * Returns a list of the 5 allowed moves: LightAttack, HeavyAttack, Block, Dodge, and Rest.
     */
    public List<Action> getLegalActions(Agent agent) {
        List<Action> actions = new ArrayList<>();
        actions.add(new Action("LightAttack", 5, 10));
        actions.add(new Action("HeavyAttack", 15, 20));
        actions.add(new Action("Block", 0, 5));
        actions.add(new Action("Dodge", 0, 15));
        actions.add(new Action("Rest", 0, -20)); // Negative cost implies recovery
        return actions;
    }

    /**
     * Simulates the transition model to generate future states.
     * Creates a deep copy of the agents to avoid mutating the current state.
     */
    public GameState getResult(Action a) {
        PlayerAgent simPlayer = player.copy();
        BossAgent simBoss = boss.copy();

        // Apply the action's damage to the simulated player 
        // and deduct the stamina cost from the simulated boss.
        simPlayer.setHp(simPlayer.getHp() - a.getDamage());
        simBoss.setStamina(simBoss.getStamina() - a.getStaminaCost());

        return new GameState(simPlayer, simBoss);
    }

    /**
     * Calculates the zero-sum score: Returns +1 if the Boss (MAX) wins, 
     * -1 if the Player (MIN) wins, and 0 for a tie or ongoing game.
     */
    public int getUtility(PlayerAgent p) {
        if (player.getHp() <= 0 && boss.getHp() <= 0) {
            return 0; // Tie
        } else if (player.getHp() <= 0) {
            return 1; // Boss wins (MAX)
        } else if (boss.getHp() <= 0) {
            return -1; // Player wins (MIN)
        }
        return 0; // Game not over or neutral
    }

    /**
     * Private helper to check if the state is terminal.
     */
    private boolean checkTerminal() {
        return player.getHp() <= 0 || boss.getHp() <= 0;
    }

    // Getters for state properties
    public PlayerAgent getPlayer() { return player; }
    public BossAgent getBoss() { return boss; }
    public boolean isGameOver() { return isGameOver; }
}
