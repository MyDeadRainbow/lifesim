package com.mdr.simulation.mob;

public class Animal extends Entity {
    public Animal(int x, int y, int width, int height) {
        super(x, y, width, height);
    }

    @Override
    public void update(long deltaTime) {
        System.out.println("Animal updated with deltaTime: " + deltaTime);
        x += 1;
        y += 1;
    }
    
}
