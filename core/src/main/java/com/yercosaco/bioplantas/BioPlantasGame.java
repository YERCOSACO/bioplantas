package com.yercosaco.bioplantas;

import com.badlogic.gdx.ApplicationAdapter;
import com.badlogic.gdx.graphics.GL20;
import com.badlogic.gdx.Gdx;
import com.badlogic.gdx.graphics.g2d.SpriteBatch;

public class BioPlantasGame extends ApplicationAdapter {

    private SpriteBatch batch;

    @Override
    public void create() {
        batch = new SpriteBatch();
        System.out.println("🌱 BioPlantas iniciado");
    }

    private int contador = 0;

@Override
public void render() {
    Gdx.gl.glClearColor(0.1f, 0.5f, 0.1f, 1);
    Gdx.gl.glClear(GL20.GL_COLOR_BUFFER_BIT);

    if (++contador % 300 == 0) {
        System.out.println("Render funcionando");
    }
}

    @Override
    public void dispose() {
        batch.dispose();
    }
}