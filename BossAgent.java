public class BossAgent extends Agent {
    private FSMController fsm;
    private AdversarialEngine engine;

    public BossAgent() {
        super();
        this.fsm = new FSMController();
        this.engine = new AdversarialEngine();
    }

    public BossAgent(int hp, int stamina) {
        super(hp, stamina);
        this.fsm = new FSMController();
        this.engine = new AdversarialEngine();
    }

    /**
     * Executes the Boss's turn sequence:
     * 1. Updates behavioral state via FSM.
     * 2. Predicts optimal move via Adversarial Engine (Minimax).
     * 3. Returns the chosen action.
     */
    public Action takeTurn(GameState currentState) {
        // Update high-level behavioral strategy
        fsm.checkTransitions(0, this.getHp());
        
        // Use tactical brain to find the best move
        return engine.getBestMove(currentState);
    }

    public StateEnum getFsmState() {
        return fsm.getCurrentState();
    }

    @Override
    public BossAgent copy() {
        // Note: In a full simulation, we might need to copy FSM state too, 
        // but for this implementation, the tactical engine handles the lookahead.
        return new BossAgent(this.getHp(), this.getStamina());
    }
}
