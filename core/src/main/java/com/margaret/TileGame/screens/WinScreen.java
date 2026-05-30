package com.margaret.TileGame.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import com.margaret.TileGame.Main;
import com.margaret.TileGame.utils.SkinFactory;

import com.badlogic.gdx.scenes.scene2d.ui.Skin;

public class WinScreen extends ScreenAdapter {

    private final Main game;

    private final boolean won;
    private final boolean hardMode;

    private Stage stage;
    private Skin skin;

    public WinScreen(Main game,
                     boolean won,
                     boolean hardMode) {

        this.game = game;
        this.won = won;
        this.hardMode = hardMode;

        stage = new Stage(new ScreenViewport());

        Gdx.input.setInputProcessor(stage);

        skin = SkinFactory.createSkin();

        createUI();
    }

    private void createUI() {

        Table table = new Table();

        table.setFillParent(true);

        String titleText;

        if(won) {
            titleText = "YOU WIN!";
        }
        else {
            titleText = "GAME OVER!";
        }

        Label title =
            new Label(titleText, skin);

        title.setFontScale(3f);

        TextButton replayButton =
            new TextButton("PLAY AGAIN", skin);

        TextButton menuButton =
            new TextButton("MAIN MENU", skin);

        replayButton.addListener(event -> {

            if(!replayButton.isPressed())
                return false;

            game.setScreen(
                new GameScreen(
                    game,
                    hardMode));

            dispose();

            return true;
        });

        menuButton.addListener(event -> {

            if(!menuButton.isPressed())
                return false;

            game.setScreen(
                new MenuScreen(game));

            dispose();

            return true;
        });

        table.add(title)
            .padBottom(60);

        table.row();

        table.add(replayButton)
            .width(300)
            .height(70)
            .padBottom(20);

        table.row();

        table.add(menuButton)
            .width(300)
            .height(70);

        stage.addActor(table);
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(
            0.05f,
            0.05f,
            0.1f,
            1f);

        Gdx.gl.glClear(
            GL20.GL_COLOR_BUFFER_BIT);

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(
        int width,
        int height) {

        stage.getViewport()
            .update(
                width,
                height,
                true);
    }

    @Override
    public void dispose() {

        stage.dispose();
        skin.dispose();
    }
}
