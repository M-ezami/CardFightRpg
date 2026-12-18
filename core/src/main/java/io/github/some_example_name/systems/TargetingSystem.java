package io.github.some_example_name.systems;

import com.badlogic.gdx.scenes.scene2d.Actor;
import io.github.some_example_name.cards.cardRelated.parents.SpellCard;
import io.github.some_example_name.data.GameState;
import io.github.some_example_name.target.parentsOrOthers.Targatable;
import io.github.some_example_name.target.parentsOrOthers.TargetingStrategy;
import io.github.some_example_name.utilities.ActorUtility;
import io.github.some_example_name.view.MonsterFieldView;
import io.github.some_example_name.view.MonsterView;
import io.github.some_example_name.view.TargetableView;

import java.util.ArrayList;
import java.util.List;

public class TargetingSystem {

    private final GameState gameState;

    public TargetingSystem(GameState gameState) {
        this.gameState = gameState;
    }

    //move MicroStrategy to card up f
    //current problme in targeting is

    public Targatable findDropTarget(Actor actor){
        Actor target = ActorUtility.findAnyParent
            actor,
            MonsterFieldView.class,
            MonsterView.class
        );

        if(target instanceof TargetableView targetableView){
            return targetableView.getTarget();
        }
        return null;

    }


    public boolean validateTargeting(Actor actor, TargetingStrategy targetingStrategy) {


        return false;
    }




    public boolean spellRequiresTargeting(SpellCard spellCard) {
        for (TargetingStrategy targetingStrategy : spellCard.getTargetingStrategy()) {
            if (targetingStrategy.requiresTarget());
            return true;
        }
        return false;
    }


    public List<Targatable> getValidTargets(SpellCard selectedSpellCard) {
        List<Targatable> possibleCardTargets = new ArrayList<>();
        for (TargetingStrategy targetingStrategy : selectedSpellCard.getTargetingStrategy()) {
            for (Targatable target : targetingStrategy.getPossibleTargets(gameState)) {
                possibleCardTargets.add(target);
            }
            // some kind of logic lets say enemy has invisibility or whatever
        }
        return possibleCardTargets;
    }

}
