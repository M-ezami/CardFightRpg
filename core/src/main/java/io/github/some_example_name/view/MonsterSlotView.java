package io.github.some_example_name.view;

import io.github.some_example_name.target.parentsOrOthers.MonsterSlot;
import io.github.some_example_name.target.parentsOrOthers.Targatable;

import java.awt.*;

public class MonsterSlotView extends BaseView implements TargetableView {
    private final MonsterSlot slot;

    private Rectangle rectangle;
    private MonsterView monsterView;




    public MonsterSlotView(MonsterSlot slot) {
        this.slot = slot;
    }

    @Override
    public void createUI() {
        this.rectangle = new Rectangle();

    }

    @Override
    public void refresh() {

    }

    @Override
    public Targatable getTarget() {
        return slot;
    }
}
