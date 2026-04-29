package com.skr.myfirstgame;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.Input;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.graphics.Texture;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class Main extends ApplicationAdapter {

    SpriteBatch batch;
    Texture img;
    float x = 100;
    float y = 100;

    @Override
    public void create() {
        batch = new SpriteBatch();
        img = new Texture("libgdx128.png");
    }

    @Override
    public void render() {
        if(Gdx.input.isKeyPressed(Input.Keys.LEFT)) x -= 5;
        if(Gdx.input.isKeyPressed(Input.Keys.RIGHT)) x += 5;
        if(Gdx.input.isKeyPressed(Input.Keys.UP)) y += 5;
        if(Gdx.input.isKeyPressed(Input.Keys.DOWN)) y -= 5;

        Gdx.gl.glClearColor(0, 0, 0, 1);
        Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

        batch.begin();
        batch.draw(img, x, y);
        batch.end();
    }

    @Override
    public void dispose() {
        batch.dispose();
        img.dispose();
    }
}
