package com.mdr;

import com.mdr.simulation.mob.Animal;
import com.mdr.simulation.tick.DrawTicker;
import com.mdr.simulation.tick.SimulationTicker;
import com.mdr.simulation.world.Ground;
import com.mdr.ui.LifePanel;
import com.mdr.ui.MainWindow;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        MainWindow window = new MainWindow();
        LifePanel panel = new LifePanel();
        window.add(panel);

        Ground ground = new Ground(800, 600);
        panel.addDrawable(ground);

        Animal animal = new Animal(50, 50, 20, 20);
        panel.addDrawable(animal);

        SimulationTicker simulationTicker = new SimulationTicker(1);
        simulationTicker.addTickListener(animal::update);
        simulationTicker.start();

        DrawTicker drawTicker = new DrawTicker(60);
        drawTicker.addTickListener(window::repaint);
        drawTicker.start();
    }
}