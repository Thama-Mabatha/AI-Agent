import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Initialize Agents
        PlayerAgent player = new PlayerAgent();
        BossAgent boss = new BossAgent();
        GameState state = new GameState(player, boss);

        System.out.println("==========================================");
        System.out.println("   HYBRID ADVERSARIAL COMBAT AGENT        ");
        System.out.println("==========================================");
        System.out.println("Battle Start: Player vs Boss!");

        while (!state.isGameOver()) {
            // 1. Display Interface Status
            System.out.println("\n------------------------------------------");
            System.out.println(String.format("PLAYER | HP: %d | Stamina: %d", 
                state.getPlayer().getHp(), state.getPlayer().getStamina()));
            System.out.println(String.format("BOSS   | HP: %d | Stamina: %d [STATE: %s]", 
                state.getBoss().getHp(), state.getBoss().getStamina(), boss.getFsmState()));
            System.out.println("------------------------------------------");

            // 2. Player Turn
            List<Action> legalActions = state.getLegalActions(state.getPlayer());
            System.out.println("Select your move:");
            for (int i = 0; i < legalActions.size(); i++) {
                System.out.println((i + 1) + ". " + legalActions.get(i));
            }

            int choice = -1;
            while (choice < 1 || choice > legalActions.size()) {
                System.out.print("Enter choice (1-5): ");
                try {
                    choice = Integer.parseInt(scanner.nextLine());
                } catch (NumberFormatException e) {
                    System.out.println("Invalid input. Please enter a number.");
                }
            }

            Action playerMove = legalActions.get(choice - 1);
            System.out.println("\n> Player uses " + playerMove.getName() + "!");
            
            // Apply Player move (Manually updating state for the loop)
            // Note: In our simple transition model, damage applies to the opponent, 
            // and stamina cost applies to the actor.
            state.getBoss().setHp(state.getBoss().getHp() - playerMove.getDamage());
            state.getPlayer().setStamina(state.getPlayer().getStamina() - playerMove.getStaminaCost());

            // Check if Player move ended the game
            state = new GameState(state.getPlayer(), state.getBoss());
            if (state.isGameOver()) break;

            // 3. Boss Turn (AI Brain)
            System.out.println("\n[AI] Boss is calculating tactical move...");
            Action bossMove = boss.takeTurn(state);
            System.out.println("> Boss performs: " + bossMove.getName() + "!");

            // Apply Boss move
            state.getPlayer().setHp(state.getPlayer().getHp() - bossMove.getDamage());
            state.getBoss().setStamina(state.getBoss().getStamina() - bossMove.getStaminaCost());

            // Refresh state for next iteration
            state = new GameState(state.getPlayer(), state.getBoss());
        }

        // 4. Terminal Outcome
        System.out.println("\n==========================================");
        System.out.println("            GAME OVER                     ");
        System.out.println("==========================================");
        
        int utility = state.getUtility(state.getPlayer());
        if (utility == 1) {
            System.out.println("RESULT: THE BOSS (MAX) HAS DEFEATED YOU.");
        } else if (utility == -1) {
            System.out.println("RESULT: CONGRATULATIONS! YOU (MIN) HAVE DEFEATED THE BOSS.");
        } else {
            System.out.println("RESULT: IT IS A DRAW.");
        }
        System.out.println("Final Stats - Player HP: " + state.getPlayer().getHp() + 
                           " | Boss HP: " + state.getBoss().getHp());
        
        scanner.close();
    }
}
