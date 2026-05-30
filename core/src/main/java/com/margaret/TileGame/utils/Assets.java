package com.margaret.TileGame.utils;

import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.audio.Sound;
import com.badlogic.gdx.graphics.Texture;

public class Assets {

    public static Texture tileBack;

    public static Texture[] easyImages;
    public static Texture[] hardImages;

    public static Sound flipSound;
    public static Sound matchSound;
    public static Sound wrongSound;
    public static Sound winSound;
    public static Sound loseSound;

    public static void load(){

        tileBack = new Texture("images/tile_back.png");

        easyImages = new Texture[]{
            new Texture("images/cringe.png"),
            new Texture("images/eii.png"),
            new Texture("images/cry.png"),
            new Texture("images/kiss.png"),
            new Texture("images/lie.png"),
            new Texture("images/puzzled.png"),
            new Texture("images/smile.png"),
            new Texture("images/smirk.png")
        };

        hardImages = new Texture[]{
            new Texture("images/cringe.png"),
            new Texture("images/eii.png"),
            new Texture("images/cry.png"),
            new Texture("images/kiss.png"),
            new Texture("images/lie.png"),
            new Texture("images/puzzled.png"),
            new Texture("images/smile.png"),
            new Texture("images/smirk.png"),
            new Texture("images/surprise.png"),
            new Texture("images/touched.png"),
            new Texture("images/unamused.png"),
            new Texture("images/upside.png")
        };

        flipSound = Gdx.audio.newSound(Gdx.files.internal("sounds/click.mp3"));
        matchSound = Gdx.audio.newSound(Gdx.files.internal("sounds/success.mp3"));
        wrongSound = Gdx.audio.newSound(Gdx.files.internal("sounds/error.mp3"));
        winSound = Gdx.audio.newSound(Gdx.files.internal("sounds/victory.mp3"));
        loseSound = Gdx.audio.newSound(Gdx.files.internal("sounds/fail.mp3"));
    }

    public static void dispose(){

        tileBack.dispose();

        for(Texture t : easyImages)
            t.dispose();

        for(Texture t :hardImages)
            t.dispose();

        flipSound.dispose();
        matchSound.dispose();
        wrongSound.dispose();
        winSound.dispose();
        loseSound.dispose();
    }
}
