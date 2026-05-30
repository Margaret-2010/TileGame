package com.margaret.TileGame.utils;

import com.badlogic.gdx.graphics.Color;
import com.badlogic.gdx.graphics.Pixmap;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.BitmapFont;
import com.badlogic.gdx.scenes.scene2d.ui.*;

public class SkinFactory {

    public static Skin createSkin() {

        Skin skin = new Skin();

        BitmapFont font = new BitmapFont();
        skin.add("default-font", font);

        Pixmap pixmap = new Pixmap(1, 1, Pixmap.Format.RGBA8888);
        pixmap.setColor(Color.DARK_GRAY);
        pixmap.fill();

        Texture texture = new Texture(pixmap);

        skin.add("background", texture);

        TextButton.TextButtonStyle buttonStyle =
            new TextButton.TextButtonStyle();

        buttonStyle.up =
            skin.newDrawable("background", Color.DARK_GRAY);

        buttonStyle.down =
            skin.newDrawable("background", Color.GRAY);

        buttonStyle.font = font;

        skin.add("default", buttonStyle);

        Label.LabelStyle labelStyle =
            new Label.LabelStyle();

        labelStyle.font = font;
        labelStyle.fontColor = Color.WHITE;

        skin.add("default", labelStyle);

        pixmap.dispose();

        return skin;
    }
}
