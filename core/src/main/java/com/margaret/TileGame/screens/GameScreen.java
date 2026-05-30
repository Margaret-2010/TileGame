package com.margaret.TileGame.screens;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.ScreenAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.Stage;
import com.badlogic.gdx.scenes.scene2d.actions.Actions;
import com.badlogic.gdx.scenes.scene2d.ui.Label;
import com.badlogic.gdx.scenes.scene2d.ui.Table;
import com.badlogic.gdx.utils.viewport.ScreenViewport;

import com.margaret.TileGame.Main;
import com.margaret.TileGame.models.TileActor;
import com.margaret.TileGame.utils.Assets;
import com.margaret.TileGame.utils.SkinFactory;

import com.badlogic.gdx.scenes.scene2d.ui.Skin;

import java.util.ArrayList;
import java.util.Collections;


public class GameScreen extends ScreenAdapter {

    private final Main game;

    private Stage stage;
    private Skin skin;

    private boolean hardMode;

    private TileActor firstTile;
    private TileActor secondTile;

    private boolean checkingMatch;

    private float timer;

    private int moves;

    private Label timerLabel;
    private Label movesLabel;

    private ArrayList<TileActor> tiles;

    private int matchedPairs;
    private int totalPairs;

    public GameScreen(Main game,
                      boolean hardMode) {

        this.game = game;
        this.hardMode = hardMode;

        stage = new Stage(new ScreenViewport());

        Gdx.input.setInputProcessor(stage);

        skin = SkinFactory.createSkin();

        if(hardMode) {
            timer = 60;
            moves = 20;
            totalPairs = 12;
        }
        else {
            timer = 45;
            totalPairs = 8;
        }

        createBoard();
    }

    private void createBoard() {

        Table root = new Table();

        root.setFillParent(true);

        stage.addActor(root);

        timerLabel =
            new Label("Time: " + (int)timer,
                skin);

        root.add(timerLabel)
            .left()
            .pad(10);

        if(hardMode) {

            movesLabel =
                new Label("Moves: " + moves,
                    skin);

            root.add(movesLabel)
                .right()
                .pad(10);
        }

        root.row();

        Table board = new Table();

        root.add(board)
            .colspan(2);

        createTiles(board);
    }

    private void createTiles(Table board) {

        tiles = new ArrayList<>();

        Texture[] source;

        int cols;
        int rows;

        if(hardMode) {

            source = Assets.hardImages;

            cols = 6;
            rows = 4;
        }
        else {

            source = Assets.easyImages;

            cols = 4;
            rows = 4;
        }

        ArrayList<TileActor> temp =
            new ArrayList<>();

        for(int i = 0; i < source.length; i++) {

            temp.add(new TileActor(
                source[i],
                Assets.tileBack,
                i));

            temp.add(new TileActor(
                source[i],
                Assets.tileBack,
                i));
        }

        Collections.shuffle(temp);

        tiles.addAll(temp);

        int index = 0;

        for(int r = 0; r < rows; r++) {

            for(int c = 0; c < cols; c++) {

                TileActor tile =
                    tiles.get(index);

                tile.getImageCell()
                    .size(120,120);

                tile.addListener(event -> {

                    if(!tile.isPressed())
                        return false;

                    handleTileClick(tile);

                    return true;
                });

                board.add(tile)
                    .size(120,120)
                    .pad(8);

                index++;
            }

            board.row();
        }
    }

    private void handleTileClick(TileActor tile) {

        if(checkingMatch)
            return;

        if(tile.isMatched())
            return;

        if(tile.isRevealed())
            return;

        Assets.flipSound.play();

        flipTile(tile);

        if(firstTile == null) {

            firstTile = tile;
            return;
        }

        secondTile = tile;

        checkingMatch = true;

        stage.addAction(
            Actions.sequence(

                Actions.delay(1f),

                Actions.run(() -> {

                    checkMatch();

                    checkingMatch = false;
                })
            )
        );
    }

    private void flipTile(TileActor tile) {

        tile.addAction(

            Actions.sequence(

                Actions.scaleTo(
                    0f,
                    1f,
                    0.15f),

                Actions.run(
                    tile::showFront),

                Actions.scaleTo(
                    1f,
                    1f,
                    0.15f)
            )
        );
    }

    private void flipBack(TileActor tile) {

        tile.addAction(

            Actions.sequence(

                Actions.scaleTo(
                    0f,
                    1f,
                    0.15f),

                Actions.run(
                    tile::showBack),

                Actions.scaleTo(
                    1f,
                    1f,
                    0.15f)
            )
        );
    }

    private void checkMatch() {

        if(firstTile == null ||
            secondTile == null)
            return;

        if(firstTile.getPairId()
            ==
            secondTile.getPairId()) {

            Assets.matchSound.play();

            firstTile.setMatched(true);
            secondTile.setMatched(true);

            firstTile.addAction(
                Actions.fadeOut(0.4f));

            secondTile.addAction(
                Actions.fadeOut(0.4f));

            matchedPairs++;

            if(matchedPairs
                >= totalPairs) {

                Assets.winSound.play();

                game.setScreen(
                    new WinScreen(
                        game,
                        true,
                        hardMode));
            }
        }
        else {

            Assets.wrongSound.play();

            flipBack(firstTile);
            flipBack(secondTile);

            if(hardMode) {

                moves--;

                movesLabel.setText(
                    "Moves: " + moves);

                if(moves <= 0) {

                    Assets.loseSound.play();

                    game.setScreen(
                        new WinScreen(
                            game,
                            false,
                            hardMode));
                }
            }
        }

        firstTile = null;
        secondTile = null;
    }

    @Override
    public void render(float delta) {

        timer -= delta;

        timerLabel.setText(
            "Time: " + (int)timer);

        if(timer <= 0) {

            Assets.loseSound.play();

            game.setScreen(
                new WinScreen(
                    game,
                    false,
                    hardMode));
        }

        Gdx.gl.glClearColor(
            0.08f,
            0.08f,
            0.12f,
            1);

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






