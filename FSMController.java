public class FSMController {
    private StateEnum currentState;
    private int healthThreshold;
    private int stateTracker;

    public FSMController() {
        this.currentState = StateEnum.NORMAL;
        this.healthThreshold = 40; // Phase shift triggers at 40 HP
        this.stateTracker = 0;
    }

    /**
     * Adjusts behavioral strategy. This will eventually tune the Adversarial Engine's 
     * heuristic weights to make the Boss more aggressive in the ENRAGED state.
     */
    public void updateWeights() {
        stateTracker++;
        System.out.println("[FSM] Weights updated: Behavioral strategy shifted to " + currentState);
    }

    /**
     * Checks for state transitions based on Boss health.
     * Triggers a self-call to updateWeights() before returning.
     */
    public StateEnum checkTransitions(float playerDistance, int bossHP) {
        if (bossHP <= healthThreshold && currentState == StateEnum.NORMAL) {
            currentState = StateEnum.ENRAGED;
            System.out.println("[FSM] Transition triggered: Entering ENRAGED phase!");
        }

        // Interaction Sequence Diagram Constraint: 
        // Always execute self-call to updateWeights before returning.
        updateWeights();

        return currentState;
    }

    // Getters for status tracking
    public StateEnum getCurrentState() {
        return currentState;
    }

    public int getStateTracker() {
        return stateTracker;
    }
}
