package io.github.some_example_name.view;

import io.github.some_example_name.target.parentsOrOthers.MonsterSlot;

import java.util.List;


    public class MonsterFieldView
        extends ContainerView<MonsterSlot, MonsterSlotView> {

        //could abstract this more perhaps makes sense
        public MonsterFieldView(List<MonsterSlot> slots) {
            super(slots, MonsterSlotView::new);

        }

    }

