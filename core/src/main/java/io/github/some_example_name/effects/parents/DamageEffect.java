package io.github.some_example_name.effects.parents;


import io.github.some_example_name.effects.MultipleRoundsEffect;
import io.github.some_example_name.target.parentsOrOthers.Targetable;
import io.github.some_example_name.target.parentsOrOthers.TargetingStrategy;

public class DamageEffect extends Effect {
protected int damageAmount;

public DamageEffect(int amount, int damageAmount) {
        super(amount);
        this.damageAmount = damageAmount;
}




    private void dealDamage(Targetable target) {
        target.takeDamage(damageAmount);
    }

    @Override
    public void applyEffectToTarget(Targetable target) {
        dealDamage(target);
    }


    @Override
    public String getDescription() {
        return amount + "damage effect";
    }





}

