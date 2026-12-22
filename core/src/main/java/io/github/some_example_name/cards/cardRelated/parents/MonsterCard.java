package io.github.some_example_name.cards.cardRelated.parents;


import io.github.some_example_name.cards.cardRelated.CardType;
import io.github.some_example_name.enitites.Monster;
import io.github.some_example_name.target.OwnMonsterSlotTarget;
import io.github.some_example_name.target.parentsOrOthers.TargetingStrategy;

public abstract class MonsterCard extends AbstractCard {

    protected Monster monster;

    public MonsterCard(String name, String description, int manaCost, Monster monster) {
        super(name, description, manaCost, new OwnMonsterSlotTarget());
        this.monster = monster;
        this.cardType = CardType.MONSTER;
    }

    public Monster getMonster() {
        return monster;
    }

}
