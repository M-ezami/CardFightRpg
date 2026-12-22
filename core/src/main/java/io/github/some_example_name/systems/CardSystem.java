package io.github.some_example_name.systems;

import com.badlogic.gdx.scenes.scene2d.Actor;
import io.github.some_example_name.cards.cardRelated.parents.Card;
import io.github.some_example_name.cards.cardRelated.parents.MonsterCard;
import io.github.some_example_name.cards.cardRelated.parents.SpellCard;
import io.github.some_example_name.data.GameState;
import io.github.some_example_name.enitites.Monster;
import io.github.some_example_name.target.parentsOrOthers.MonsterSlot;
import io.github.some_example_name.target.parentsOrOthers.Targetable;

import java.util.ArrayList;
import java.util.List;

public class CardSystem {
    private final GameState gameState;
    private final TargetingSystem targetingSystem;

    public CardSystem(GameState gameState, TargetingSystem targetingSystem) {
        this.gameState = gameState;
        this.targetingSystem = targetingSystem;
    }

    public boolean cardCanBePlayed(Card card, Targetable target) {
        List<Card> hand =  gameState.getHand();
        if(hand.contains(card)) {
            if(card instanceof MonsterCard monsterCard && target instanceof MonsterSlot monsterSlot){
                monsterSlot.setMonster(monsterCard.getMonster());
                hand.remove(card);

                return true;
            }

        }
       return false;

    }




    public void validateSingleTargetAttack(Monster monster, Card card) {
        validationHelperForSingleTarget(gameState.getOpponents(), monster, card);
    }

    public void validateSingleTargetBuff(Monster monster, Card card) {
        validationHelperForSingleTarget(gameState.getFriendlyMonsters(), monster, card);
    }


    // "? extends" because the helper only reads from the list: List<Opponent> and
    // List<Monster> are unrelated types without it, and no cast fixes that honestly.
    private void validationHelperForSingleTarget(List<? extends Monster> monsters, Monster monster, Card card) {
        if (monsters.contains(monster)) {
            if (card instanceof SpellCard spellCard) {
                spellCard.applyEffects(monster);
                gameState.getHand().remove(card);
            }
        }
    }

}











