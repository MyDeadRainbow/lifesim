package com.mdr.simulation.entity;

import com.mdr.simulation.functions.Simulatable;
import com.mdr.ui.functions.Drawable;

public abstract class Entity implements Drawable, Simulatable {
    protected int x;
    protected int y;
    protected int width;
    protected int height;

    public Entity(int x, int y, int width, int height) {
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    // public abstract void update(Long deltaTime);

    // public void draw(java.awt.Graphics g) {
    //     g.setColor(java.awt.Color.RED);
    //     g.fillRect(x - width / 2, y - height / 2, width, height);
    // }
}
