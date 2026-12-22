package io.github.some_example_name.target;

import io.github.some_example_name.data.GameState;

import io.github.some_example_name.target.parentsOrOthers.MonsterSlot;
import io.github.some_example_name.target.parentsOrOthers.Targetable;
import io.github.some_example_name.target.parentsOrOthers.TargetingStrategy;

import java.util.List;

public class OwnMonsterSlotTarget implements TargetingStrategy {

    @Override
    public List<Targetable> getPossibleTargets(GameState gameState) {
        return List.of();
    }

    @Override
    public boolean isValidTarget(Targetable target) {
        if (target instanceof MonsterSlot slot) {
            if (!slot.isOccupied()) return true;
        }
        return false;
    }
}

