package com.margaret.TileGame.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Skin;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.scenes.scene2d.ui.TextButton;
import com.badlogic.gdx.utils.viewport.ScreenViewport;
import com.margaret.TileGame.Main;
import com.margaret.TileGame.utils.SkinFactory;

public class MenuScreen extends ScreenAdapter {

    private final Main game;

    private Stage stage;
    private Skin skin;

    public MenuScreen(Main game) {

        this.game = game;

        stage = new Stage(new ScreenViewport());

        Gdx.input.setInputProcessor(stage);

        skin = SkinFactory.createSkin();

        createUI();
    }

    private void createUI() {

        Table table = new Table();
        table.setFillParent(true);

        Label title = new Label("TILE MATCHING GAME", skin);

        title.setFontScale(2.5f);

        TextButton easyButton =
            new TextButton("Easy Mode", skin);

        TextButton hardButton =
            new TextButton("Hard Mode", skin);

        easyButton.addListener(event -> {

            if (!easyButton.isPressed())
                return false;

            game.setScreen(
                new GameScreen(game, false));

            dispose();

            return true;
        });

        hardButton.addListener(event -> {

            if (!hardButton.isPressed())
                return false;

            game.setScreen(
                new GameScreen(game, true));

            dispose();

            return true;
        });

        table.add(title).padBottom(60);

        table.row();

        table.add(easyButton)
            .width(250)
            .height(60)
            .padBottom(20);

        table.row();

        table.add(hardButton)
            .width(250)
            .height(60);

        stage.addActor(table);
    }

    @Override
    public void render(float delta) {

        Gdx.gl.glClearColor(
            0.08f,
            0.08f,
            0.15f,
            1
        );

        Gdx.gl.glClear(
            GL20.GL_COLOR_BUFFER_BIT
        );

        stage.act(delta);
        stage.draw();
    }

    @Override
    public void resize(int width, int height) {

        stage.getViewport().update(
            width,
            height,
            true
        );
    }

    @Override
    public void dispose() {

        stage.dispose();
        skin.dispose();
    }
}
