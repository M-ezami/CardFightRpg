package io.github.some_example_name.view;

import io.github.some_example_name.target.parentsOrOthers.Targetable;

public interface TargetableView {
    Targetable getTarget();
    void setHighlight( boolean highlight );

}
