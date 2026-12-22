package io.github.some_example_name.systems;

import com.badlogic.gdx.scenes.scene2d.Actor;

import io.github.some_example_name.data.GameState;
import io.github.some_example_name.target.parentsOrOthers.MonsterSlot;
import io.github.some_example_name.target.parentsOrOthers.Targetable;
import io.github.some_example_name.target.parentsOrOthers.TargetingStrategy;
import io.github.some_example_name.view.TargetableView;

import java.util.List;

// next step ismove finddroptarget this souldnt know about ui
// fix target is correct should check with targetingstrategy
//cardsystem logic check b
public class TargetingSystem {

    private final GameState gameState;

    public TargetingSystem(GameState gameState) {
        this.gameState = gameState;
    }

    public Targetable findDropTarget(Actor actor) {
        while (actor != null) {
            if (actor instanceof TargetableView targetableView) {
                return targetableView.getTarget();
            }

            actor = actor.getParent();
        }

        return null;
    }


    public boolean targetIsCorrect(Actor actor, TargetingStrategy targetingStrategy) {
        Targetable target = findDropTarget(actor);
        if (target != null && targetingStrategy.isValidTarget(target)) {
            if ( target instanceof MonsterSlot && gameState.getFriendlyMonsterSlots().contains(target)) {
                return true;
            }
            if(target instanceof)
        }
        return false;
    }

    public List<Targetable> getAllValidTargets(TargetingStrategy targetingStrategy) {
        return targetingStrategy.getPossibleTargets(gameState);
    }


}
