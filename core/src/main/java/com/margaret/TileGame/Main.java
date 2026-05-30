package com.margaret.TileGame;

import com.badlogic.gdx.Game;
import com.margaret.TileGame.screens.MenuScreen;

/** {@link com.badlogic.gdx.ApplicationListener} implementation shared by all platforms. */
public class Main extends Game {
    @Override
    public void create() {
        this.setScreen(new MenuScreen(this));
    }



    @Override
    public void render() {
        super.render();
    }

}
