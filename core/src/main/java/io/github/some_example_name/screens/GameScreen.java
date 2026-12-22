package io.github.some_example_name.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.utils.ScreenUtils;
import com.badlogic.gdx.utils.viewport.FitViewport;
import com.badlogic.gdx.utils.viewport.Viewport;
import io.github.some_example_name.GdxGame;
import io.github.some_example_name.data.GameState;
import io.github.some_example_name.enitites.EasyEnemy;
import io.github.some_example_name.enitites.Opponent;
import io.github.some_example_name.enitites.Player;

import io.github.some_example_name.ui.Assets;

import java.util.ArrayList;
import java.util.List;

/**
 * Entry point for a combat encounter.
 * Responsible for constructing and wiring the object graph:
 * GameState → CombatSystem → TurnDirector
 */
public class GameScreen extends ScreenAdapter {

    private final GdxGame game;
    private Player player;
    private final List<Opponent> opponents;
    private final Texture background;
    private final Viewport uiViewport;


    public GameScreen(GdxGame game, Assets assets) {
        this.game = game;
        this.opponents = new ArrayList<>();
        this.background = new Texture("home-screen.png");
        this.uiViewport = new FitViewport(background.getWidth(), background.getHeight());
    }

    private void createOpponents() {

    }

    private void startCombat() {
        // worth reconsidering self contained combatscreen
        this.player = new Player();

        GameState gameState = new GameState(player, opponents);
        gameState.getOpponentMonsterSlots().get(0).setMonster(new EasyEnemy(game.getAssets()));
        CombatScreen combatScreen = new CombatScreen(gameState, game);
        game.setScreen(combatScreen);

    }



    @Override
    public void render(float delta) {
        ScreenUtils.clear(Color.BLACK);

        if (Gdx.input.isKeyJustPressed(Input.Keys.SPACE)) {
            startCombat();
            return;
        }
        uiViewport.apply(true);
        game.getBatch().setProjectionMatrix(uiViewport.getCamera().combined);
        game.getBatch().begin();
        game.getBatch().draw(background, 0, 0);

        game.getBatch().end();
    }

    @Override
    public void hide() {
        background.dispose();
    }

    @Override
    public void resize(int width, int height) {
        uiViewport.update(width, height, true);
    }
}
