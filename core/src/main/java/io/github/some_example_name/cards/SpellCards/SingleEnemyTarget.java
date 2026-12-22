package io.github.some_example_name.cards.SpellCards;

import io.github.some_example_name.data.GameState;
import io.github.some_example_name.target.parentsOrOthers.Targetable;
import io.github.some_example_name.target.parentsOrOthers.TargetingStrategy;

import java.util.List;

public class SingleEnemyTarget implements TargetingStrategy {
    @Override
    public List<Targetable> getPossibleTargets(GameState gameState) {
        return List.of();
    }

    @Override
    public boolean isValidTarget(Targetable target) {
        return false;
    }
}
