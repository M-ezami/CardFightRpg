package io.github.some_example_name.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Touchable;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import io.github.some_example_name.target.parentsOrOthers.MonsterSlot;
import io.github.some_example_name.target.parentsOrOthers.Targetable;

public class MonsterSlotView extends BaseView implements TargetableView {

    private static final int WIDTH = 200;
    private static final int HEIGHT = 150;
    private static final int BORDER_THICKNESS = 3;

    private final MonsterSlot slot;

    private Texture borderTexture;
    private Image border;
    private MonsterView monsterView;
    private boolean highlighted;

    public MonsterSlotView(MonsterSlot slot) {
        this.slot = slot;
        createUI();
    }

    @Override
    public void createUI() {
        Pixmap pixmap = new Pixmap(WIDTH, HEIGHT, Pixmap.Format.RGBA8888);
        pixmap.setColor(Color.WHITE);

        for (int i = 0; i < BORDER_THICKNESS; i++) {
            pixmap.drawRectangle(i, i, WIDTH - i * 2, HEIGHT - i * 2);
        }

        borderTexture = new Texture(pixmap);
        pixmap.dispose();

        border = new Image(borderTexture);
        border.setColor(Color.GOLD);
        border.getColor().a = 0.2f;
        border.setTouchable(Touchable.disabled);

        add(border).size(WIDTH, HEIGHT);
        setTouchable(Touchable.enabled);
    }

    @Override
    protected void onRefresh() {
        var monster = slot.getMonster();
        if (monsterView != null && monsterView.getMonster() != monster) {
            monsterView.remove();
            monsterView = null;
        }

        if (monsterView == null && monster != null) {
            monsterView = new MonsterView(monster);
            addActor(monsterView);
            invalidate();
        }
    }

    @Override
    public void layout() {
        super.layout();

        if (monsterView != null) {
            monsterView.setBounds(
                border.getX(), border.getY(), WIDTH, HEIGHT
            );
        }
    }

    @Override
    public Targetable getTarget() {
        return slot;
    }

    @Override
    public void setHighlight(boolean highlight) {
        if (this.highlighted == highlight) return;

        this.highlighted = highlight;
        border.clearActions();

        if (highlight) {
            border.addAction(Actions.forever(Actions.sequence(
                Actions.alpha(1f, 0.5f),
                Actions.alpha(0.2f, 0.5f)
            )));
        } else {
            border.getColor().a = 0.2f;
        }
    }

    public void dispose() {
        borderTexture.dispose();
    }
}
