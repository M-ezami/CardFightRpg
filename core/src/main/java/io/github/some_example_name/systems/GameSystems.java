package io.github.some_example_name.systems;

import io.github.some_example_name.data.GameState;

public class GameSystems {
    private final GameState gameState;
    private final CardSystem cardSystem;
    private final TargetingSystem targetingSystem;

    public GameSystems(GameState gameState) {
        this.gameState = gameState;
        this.targetingSystem = new TargetingSystem(gameState);
        this.cardSystem = new CardSystem(gameState, targetingSystem);

    }


    public CardSystem getCardSystem() {
        return cardSystem;
    }

    public TargetingSystem getTargetingSystem() {
        return targetingSystem;
    }
}
