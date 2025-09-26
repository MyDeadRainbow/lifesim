package com.mdr.simulation.world;

import com.mdr.ui.functions.Drawable;

public class Ground implements Drawable{
    private int width;
    private int height;

    public Ground(int width, int height) {
        this.width = width;
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public void draw(java.awt.Graphics g) {
        g.setColor(java.awt.Color.GREEN);
        g.fillRect(0, 0, width, height);
    }
}
