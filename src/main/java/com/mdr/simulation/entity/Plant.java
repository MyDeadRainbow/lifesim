package com.mdr.simulation.entity;

public abstract class Plant extends Entity {
    int size;
    int food;
    int water;

    public Plant(int x, int y, int width, int height, int size) {
        super(x, y, width, height);
        this.size = size;
    }
    
    public abstract void grow();

    public abstract void reproduce();
}
