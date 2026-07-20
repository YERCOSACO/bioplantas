package com.yercosaco.bioplantas;

import com.badlogic.gdx.backends.lwjgl3.Lwjgl3Application;
import com.badlogic.gdx.backends.lwjgl3.Lwjgl3ApplicationConfiguration;

public class Lwjgl3Launcher {

    public static void main(String[] args) {

        Lwjgl3ApplicationConfiguration config =
                new Lwjgl3ApplicationConfiguration();

        config.setTitle("BioPlantas");
        config.setWindowedMode(800,600);

        new Lwjgl3Application(
                new BioPlantasGame(),
                config
        );
    }
}
