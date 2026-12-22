package io.github.some_example_name.cards.cardRelated.parents;


import io.github.some_example_name.cards.cardRelated.CardType;

import io.github.some_example_name.target.parentsOrOthers.TargetingStrategy;


public abstract class AbstractCard implements Card {
    protected String name;
    protected String description;
    protected int manaCost;
    protected CardType cardType;
    protected TargetingStrategy targetingStrategy;

    protected AbstractCard(String name, String description, int manaCost, TargetingStrategy targetingStrategy) {
        this.name = name;
        this.description = description;
        this.manaCost = manaCost;
        this.targetingStrategy = targetingStrategy;
    }

    //not every card must have a targetingstrategy some can just be thrown and target is determined... well maybe
    protected AbstractCard(String name, String description, int manaCost) {
        this.name = name;
        this.description = description;
        this.manaCost = manaCost;
    }

    @Override
    public TargetingStrategy getTargetingStrategy() {
        return targetingStrategy;
    }

    @Override
    public CardType getCardType() {
        return cardType;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public int getManaCost() {
        return manaCost;
    }


}
