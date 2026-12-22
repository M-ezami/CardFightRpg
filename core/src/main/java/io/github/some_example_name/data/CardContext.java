package io.github.some_example_name.data;

import io.github.some_example_name.cards.cardRelated.parents.Card;
import io.github.some_example_name.target.parentsOrOthers.Targetable;

public record CardContext(boolean isMonsterField, Targetable target, Card card) {
}
