package io.github.some_example_name.view;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Image;
import io.github.some_example_name.enitites.Monster;
import io.github.some_example_name.enitites.Opponent;
import com.badlogic.gdx.utils.Scaling;
import io.github.some_example_name.ui.MonsterAsset;

public class MonsterView extends BaseView {

    private static final float MONSTER_WIDTH = 200;
    private static final float MONSTER_HEIGHT = 150;
    private static final Color HIGHLIGHT_COLOR = Color.GOLD;



    private final Texture texture;
    private final Monster monster;
    private Image monsterImage;
    private MonsterAsset monsterAsset;
    private boolean highlighted;



    public MonsterView(Texture texture, Monster monster) {
        this.texture = texture;
        this.monster = monster;
    }

    public MonsterView(Monster monster) {
        this.monsterAsset = MonsterAsset.getMonsterAsset();
        this.texture = monster instanceof Opponent ? monsterAsset.getOpponentTexture() : monsterAsset.getCurrentTexture();
        this.monster = monster;
        createUI();
    }

    @Override
    public void createUI() {
        monsterImage = new Image(texture);
        monsterImage.setScaling(Scaling.fit);
        add(monsterImage).height(MONSTER_HEIGHT).width(MONSTER_WIDTH);

        setDebug(true);
    }

    public Monster getMonster() {
        return monster;
    }

    public void setHighlighted(boolean highlighted) {
        if (this.highlighted == highlighted) return;
        this.highlighted = highlighted;

        monsterImage.clearActions();
        if (highlighted) {
            monsterImage.addAction(Actions.forever(Actions.sequence(
                Actions.color(HIGHLIGHT_COLOR, 0.4f),
                Actions.color(Color.WHITE, 0.4f)
            )));
        } else {
            monsterImage.setColor(Color.WHITE);
        }
    }
}
