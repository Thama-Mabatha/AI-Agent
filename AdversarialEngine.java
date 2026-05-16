import java.util.List;

public class AdversarialEngine {
    private int maxSearchDepth;
    private float[] heuristicWeights;

    public AdversarialEngine() {
        this.maxSearchDepth = 3; // Standard depth for real-time performance
        this.heuristicWeights = new float[]{1.0f, 1.0f, 0.5f}; // w1, w2, w3 (Tuned slightly for stamina balance)
    }

    /**
     * Entry point for the BossAgent to decide its next move.
     */
    public Action getBestMove(GameState state) {
        List<Action> legalActions = state.getLegalActions(state.getBoss());
        Action bestAction = null;
        float bestValue = Float.NEGATIVE_INFINITY;

        float alpha = Float.NEGATIVE_INFINITY;
        float beta = Float.POSITIVE_INFINITY;

        for (Action action : legalActions) {
            GameState resultState = state.getResult(action);
            // After Boss (MAX) moves, it's the Player's (MIN) turn in the search
            float value = alphaBetaSearch(resultState, alpha, beta, maxSearchDepth - 1, false);
            
            if (value > bestValue) {
                bestValue = value;
                bestAction = action;
            }
            alpha = Math.max(alpha, bestValue);
        }

        return bestAction;
    }

    /**
     * Recursive Minimax with Alpha-Beta Pruning.
     * @param isMax True if it's the Boss's turn, False if it's the Player's turn.
     */
    private float alphaBetaSearch(GameState state, float alpha, float beta, int depth, boolean isMax) {
        // Base case 1: Terminal state
        if (state.isGameOver()) {
            return (float) state.getUtility(state.getPlayer());
        }

        // Base case 2: Depth cutoff
        if (depth == 0) {
            return evaluateHeuristic(state);
        }

        if (isMax) {
            float value = Float.NEGATIVE_INFINITY;
            for (Action action : state.getLegalActions(state.getBoss())) {
                value = Math.max(value, alphaBetaSearch(state.getResult(action), alpha, beta, depth - 1, false));
                alpha = Math.max(alpha, value);
                if (beta <= alpha) {
                    break; // Beta Pruning
                }
            }
            return value;
        } else {
            float value = Float.POSITIVE_INFINITY;
            for (Action action : state.getLegalActions(state.getPlayer())) {
                value = Math.min(value, alphaBetaSearch(state.getResult(action), alpha, beta, depth - 1, true));
                beta = Math.min(beta, value);
                if (beta <= alpha) {
                    break; // Alpha Pruning
                }
            }
            return value;
        }
    }

    /**
     * Heuristic evaluation: EVAL(s) = w1(Boss HP) - w2(Player HP) + w3(Stamina)
     */
    private float evaluateHeuristic(GameState state) {
        float bossHP = (float) state.getBoss().getHp();
        float playerHP = (float) state.getPlayer().getHp();
        float bossStamina = (float) state.getBoss().getStamina();

        // Formula: w1*BossHP - w2*PlayerHP + w3*Stamina
        return (heuristicWeights[0] * bossHP) 
             - (heuristicWeights[1] * playerHP) 
             + (heuristicWeights[2] * bossStamina);
    }
}
