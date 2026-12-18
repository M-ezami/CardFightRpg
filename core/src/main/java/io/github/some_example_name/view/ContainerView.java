package io.github.some_example_name.view;


import com.badlogic.gdx.scenes.scene2d.Actor;
import com.badlogic.gdx.utils.SnapshotArray;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;

/**
 * Renders one view per model and keeps itself in sync with the model list it was given.
 * The list is the single source of truth: add or remove a model anywhere in the game logic
 * and the container picks it up on the next frame, nobody has to notify anything.
 * Views are reused across refreshes, so an actor keeps its identity and its running actions
 * for as long as its model stays in the list.
 */
public abstract class ContainerView<M, V extends BaseView> extends BaseView {

    private static final float VIEW_SPACING = 30f;

    private final List<M> models;
    private final Function<M, V> viewFactory;
    // map where key is card for instacne and v is view
    private final Map<M, V> viewsByModel = new HashMap<>();

    //function viewfactory is a fucntion which takes m and returns v for example for handview it takes cards and returns views for them
    public ContainerView(List<M> models, Function<M, V> viewFactory) {
        this.models = models;
        this.viewFactory = viewFactory;
        createUI();
    }

    /** The view currently rendering the given model, or null if that model is not in this container. */
    protected V viewOf(Object model) {
        return viewsByModel.get(model);
    }

    @Override
    public void createUI() {
        left();
        refresh();
    }

    @Override
    public void act(float delta) {
        // super first: it advances the children's actions and finishes iterating them
        // before refresh() is allowed to touch the child list.
        super.act(delta);
        refresh();
    }
    // the way this works is refresh just keeps checking the reference of the list and if it changed we realize int his method
    @Override
    public void refresh() {
        viewsByModel.keySet().retainAll(models);

        List<V> desired = new ArrayList<>(models.size());
        for (M model : models) {
            desired.add(viewsByModel.computeIfAbsent(model, viewFactory));
        }

        if (matchesChildren(desired)) return;

        clearChildren();
        for (V view : desired) {
            add(view).spaceRight(VIEW_SPACING);
        }
    }

    /** Nothing changed since last frame, so leave the table alone instead of rebuilding it. */
    private boolean matchesChildren(List<V> desired) {
        SnapshotArray<Actor> children = getChildren();
        if (children.size != desired.size()) return false;
        for (int i = 0; i < desired.size(); i++) {
            if (children.get(i) != desired.get(i)) return false;
        }
        return true;
    }
}
