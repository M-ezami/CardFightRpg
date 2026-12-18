package io.github.some_example_name.data;

import io.github.some_example_name.cards.cardRelated.parents.Card;
import io.github.some_example_name.enitites.Monster;
import io.github.some_example_name.enitites.Opponent;
import io.github.some_example_name.enitites.Player;
import io.github.some_example_name.events.utilities.RoundPhase;
import io.github.some_example_name.target.parentsOrOthers.MonsterSlot;
import io.github.some_example_name.target.parentsOrOthers.Targatable;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    // if we ever decide that deck or monsters live outside of combat they should bem oved to player

    private int friendlyMonstersSlotAmount = 5;
    private int opponentsSlotAmount = 5;

    private final Player player;
    private final List<Opponent> opponents;
    private final List<Card> selectedCards;
    private final List<MonsterSlot> friendlyMonsterSlots;
    private final List<MonsterSlot> opponentMonsterSlots;

    private RoundPhase roundPhase = RoundPhase.SPELL_PHASE;

    public GameState(Player player, List<Opponent> opponents) {
        this.selectedCards = new ArrayList<>();
        this.player = player;
        this.opponents = opponents;

        this.friendlyMonsterSlots = new ArrayList<>();
        this.opponentMonsterSlots = new ArrayList<>();
        createMonsterSlots(friendlyMonsterSlots, friendlyMonstersSlotAmount);
        createMonsterSlots(opponentMonsterSlots, opponentsSlotAmount);
    }

    public int getFriendlyMonstersSlotAmount() {
        return friendlyMonstersSlotAmount;
    }

    public int getOpponentsSlotAmount() {
        return opponentsSlotAmount;
    }

    public List<MonsterSlot> getOpponentMonsterSlots() {
        return opponentMonsterSlots;
    }

    public List<MonsterSlot> getFriendlyMonsterSlots() {
        return friendlyMonsterSlots;
    }


    private void createMonsterSlots(List<MonsterSlot> monsterSlots, int amount) {
        for (int i = 0; i < amount; i++) {
            monsterSlots.add(new MonsterSlot());
        }
    }

    public RoundPhase getRoundPhase() {
        return roundPhase;
    }

    public void setRoundPhase(RoundPhase roundPhase) {
        this.roundPhase = roundPhase;
    }

    public List<Card> getSelectedCards() {
        return selectedCards;
    }

    public List<Monster> getFriendlyMonsters() {
        return player.getMonsters();

    }

    public void remove(Targatable targatable) {
        if (targatable instanceof Monster) {
            getFriendlyMonsters().remove((Monster) targatable);
        }
        if (targatable instanceof Opponent) {
            opponents.remove((Opponent) targatable);
        }
    }

    public Player getPlayer() {
        return player;
    }

    public List<Opponent> getOpponents() {
        return opponents;
    }


    public Cards getCards() {
        return player.getCards();
    }

    public List<Card> getHand() {
        return player.getCards().getHand();
    }

    public List<Card> getTempSpellFieldCards() {
        return player.getCards().getTempFieldSpellCards();
    }

    public List<Card> getTempMonsterFieldSpellCards() {
        return player.getCards().getTempFieldMonsterSpellCards();
    }

}
