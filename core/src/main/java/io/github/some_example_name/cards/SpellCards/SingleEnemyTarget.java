package io.github.some_example_name.cards.SpellCards;

import io.github.some_example_name.data.GameState;
import io.github.some_example_name.enitites.Opponent;
import io.github.some_example_name.target.parentsOrOthers.SingleTargetStrategy;
import io.github.some_example_name.target.parentsOrOthers.Targatable;

import java.util.ArrayList;
import java.util.List;

public class SingleEnemyTarget extends SingleTargetStrategy {


    @Override
    public List<Targatable> getPossibleTargets(GameState gameState) {
        return new ArrayList<>(gameState.getOpponents());
    }

    @Override
    public boolean isValidTarget(Targatable target) {
        return target instanceof Opponent;
    }

    @Override
    public boolean requiresTarget() {
        return false;
    }
}
