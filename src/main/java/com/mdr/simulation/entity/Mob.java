package com.mdr.simulation.entity;

import com.mdr.simulation.entity.brain.Brain;

public abstract class Mob extends Entity {
    private final Brain brain;

    public Mob(int x, int y, int width, int height, Brain brain) {
        super(x, y, width, height);
        this.brain = brain;
    }

    // @Override
    // public void update(long deltaTime) {
    //     // System.out.println("Animal updated with deltaTime: " + deltaTime);
    //     x += 1;
    //     y += 1;
    // }
    
    @Override
    public int getZIndex() {
        return 1; // Animals are drawn above the ground
    }
}
