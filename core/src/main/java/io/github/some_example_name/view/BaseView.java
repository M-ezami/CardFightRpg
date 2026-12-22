package io.github.some_example_name.view;

import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import io.github.some_example_name.target.parentsOrOthers.Targetable;
import io.github.some_example_name.ui.Assets;

import java.util.List;


//not entirely sure about this abstraction but who cares
public abstract class BaseView extends Table {
    protected Assets assets;

    public BaseView(Assets assets) {
        this.assets = assets;
        createUI();
    }
    public BaseView() {
    }

    //very sketch
    public void highlightViews(List<Targetable> targetables) {
        if (this instanceof TargetableView view) {
            view.setHighlight(targetables.contains(view.getTarget()));
        }

        for (Actor child : getChildren()) {
            if (child instanceof BaseView baseView) {
                baseView.highlightViews(targetables);
            }
        }
    }
    public abstract void createUI();

    /** Update this view before visiting its current children. */
    public final void refresh() {
        onRefresh();
        for (Actor child : getChildren()) {
            if (child instanceof BaseView view) {
                view.refresh();
            }
        }
    }

    protected void onRefresh() {
    }
}
