package io.github.some_example_name.target.parentsOrOthers;

public abstract class SingleTargetStrategy implements TargetingStrategy {



    //maybe if gettargets != null return true
    @Override
    public boolean requiresTarget() {
        return true;
    }
}
