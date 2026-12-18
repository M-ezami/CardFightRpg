package io.github.some_example_name.inputs.InputController;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import io.github.some_example_name.cards.cardRelated.parents.Card;

import io.github.some_example_name.cards.cardRelated.parents.SpellCard;
import io.github.some_example_name.systems.CardSystem;
import io.github.some_example_name.systems.TargetingSystem;
import io.github.some_example_name.target.parentsOrOthers.Targatable;
import io.github.some_example_name.utilities.ActorUtility;
import io.github.some_example_name.view.BoardView;
import io.github.some_example_name.view.CardView;
import io.github.some_example_name.view.MonsterFieldView;

public class CardController implements Controller<CardView> {

    private CardView selectedCardView;
    private Card selectedCard;

    private float startX;
    private float startY;

    private float dragStartX;
    private float dragStartY;

    private final CardSystem cardSystem;
    private final BoardView boardView;
    private final TargetingSystem targetingSystem;


    public CardController(CardSystem cardSystem, TargetingSystem targetingSystem, BoardView boardView) {
        this.cardSystem = cardSystem;
        this.targetingSystem = targetingSystem;
        this.boardView = boardView;

    }

    @Override
    public void touchDown(CardView card, float x, float y) {

        if (selectedCardView != null) {
            selectedCardView.setPosition(startX, startY);
        }

        selectedCardView = card;
        this.selectedCard = selectedCardView.getCard();
        if (selectedCard instanceof SpellCard spellCard) {
            boardView.highlightSwitch(targetingSystem.getValidTargets(spellCard), true);
        }

        startX = card.getX();
        startY = card.getY();

        dragStartX = x;
        dragStartY = y;

        card.moveBy(0, 100f);
    }

    @Override
    public void touchDragged(CardView card, float x, float y) {
        card.setPosition(startX + (x - dragStartX), startY + (y - dragStartY));

    }

    @Override
    public void touchUp(CardView cardView, float x, float y) {
        cardView.setTouchable(Touchable.disabled);
        Actor hitActor = cardView.getStage().hit(x, y, true);

        cardView.setTouchable(Touchable.enabled);
        Card card = cardView.getCard();
        if (card != null) {
            Targatable target  = targetingSystem.findDropTarget(hitActor);

            if (target instanceof MonsterFieldView) {
                cardSystem.trySummon(card);
            }

            if (target instanceof MonsterView monsterView) {
                cardSystem.tryPlayOnMonster(card, monsterView.getMonster());
            }

            if (target instanceof OpponentView) {
                cardSystem.tryPlayOnOpponent(card);
            }

        }
    }
}


//    @Override
//    public void touchUp(CardView cardView, float x, float y) {
//        // x and y are already stage coordinates: the listener sits on the stage, not on the card.
//        // The dragged card is still under the pointer, so hide it from the hit test.
//       Card card = cardView.getCard();
//       if (card instanceof SpellCard spellCard) {
//           if(spellCard.getTargetingStrategies().contains(  instanceof SingleTargetStrategy )
//       }
//        cardView.setTouchable(Touchable.disabled);
//        Actor hitActor = cardView.getStage().hit(x, y, true);
//        cardView.setTouchable(Touchable.enabled);
//        Card card = cardView.getCard();
//        MonsterView monsterView = findMonsterView(hitActor);
//
//        if (monsterView != null) {
//            Monster monster = monsterView.getMonster();
//            if (isOpponent(monsterView)) {
//               cardSystem.validateAttack(monster, card);
//            } else {
//                cardSystem.validateBuff(monster, card);
//            }
//        }
//
//
//        cardView.setPosition(startX, startY);
//        selectedCardView = null;
//        if (selectedCard instanceof SpellCard spellCard) {
//            boardView.highlightSwitch(cardSystem.getValidTargets(spellCard), false);
//        }
//
//
//    }


}
