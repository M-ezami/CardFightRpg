package io.github.some_example_name.view;

import io.github.some_example_name.enitites.Opponent;

import java.util.List;

public class OpponentView extends ContainerView<Opponent, MonsterView> {

    public OpponentView(List<Opponent> opponents) {
        super(opponents, MonsterView::new);
    }
}
