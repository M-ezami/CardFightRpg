package io.github.some_example_name.target.parentsOrOthers;

import io.github.some_example_name.enitites.Monster;

public class MonsterSlot extends Targetable {
    private Monster monster;

    public boolean isOccupied( ){
        if (monster == null){
            return false;
        }
        return true;
    }


    public Monster getMonster() {
        return monster;
    }

    public void setMonster(Monster monster) {
        this.monster = monster;
    }
}
