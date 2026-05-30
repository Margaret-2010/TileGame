package com.margaret.TileGame.models;

import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.scenes.scene2d.ui.ImageButton;
import com.badlogic.gdx.scenes.scene2d.utils.TextureRegionDrawable;
import com.badlogic.gdx.graphics.g2d.TextureRegion;

public class TileActor extends ImageButton {

    private Texture frontTexture;
    private Texture backTexture;

    private boolean revealed;
    private boolean matched;

    private int pairId;

    public TileActor(Texture frontTexture,
                     Texture backTexture,
                     int pairId) {

        super(new TextureRegionDrawable(
            new TextureRegion(backTexture)));

        this.frontTexture = frontTexture;
        this.backTexture = backTexture;
        this.pairId = pairId;
    }

    public void showFront() {

        getStyle().imageUp =
            new TextureRegionDrawable(
                new TextureRegion(frontTexture));

        revealed = true;
    }

    public void showBack() {

        getStyle().imageUp =
            new TextureRegionDrawable(
                new TextureRegion(backTexture));

        revealed = false;
    }

    public Texture getFrontTexture() {
        return frontTexture;
    }

    public int getPairId() {
        return pairId;
    }

    public boolean isRevealed() {
        return revealed;
    }

    public boolean isMatched() {
        return matched;
    }

    public void setMatched(boolean matched) {
        this.matched = matched;
    }
}
