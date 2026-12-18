package io.github.some_example_name.view;

import io.github.some_example_name.cards.cardRelated.parents.Card;
import java.util.List;

public class HandView extends ContainerView<Card, CardView> {

    public HandView(List<Card> hand) {
        super(hand, CardView::new);
    }
}
