package com.mdr;

import com.mdr.simulation.entity.Mob;
import com.mdr.simulation.entity.animals.Deer;
import com.mdr.simulation.tick.DrawTicker;
import com.mdr.simulation.tick.SimulationTicker;
import com.mdr.simulation.world.Terrain;
import com.mdr.ui.LifePanel;
import com.mdr.ui.MainWindow;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        MainWindow window = new MainWindow();
        LifePanel panel = new LifePanel();
        window.add(panel);

        Terrain ground = new Terrain(800, 600);
        panel.addDrawable(ground);

        Mob animal = new Deer(50, 50);
        panel.addDrawable(animal);

        SimulationTicker simulationTicker = SimulationTicker.instance;
        simulationTicker.setTicksPerSecond(1);
        simulationTicker.addTickListener(animal::update);
        simulationTicker.start();

        DrawTicker drawTicker = new DrawTicker(60);
        drawTicker.addTickListener(window::repaint);
        drawTicker.start();
    }
}