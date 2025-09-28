package com.mdr.ui;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;

import com.mdr.simulation.world.Terrain;
import com.mdr.ui.functions.Drawable;

public class LifePanel extends JPanel {
    
    private final List<Drawable> drawables;

    public LifePanel() {
        drawables = new ArrayList<>();        
    }

    public void addDrawable(Drawable d) {
        drawables.add(d);
    }

    public void removeDrawable(Drawable d) {
        drawables.remove(d);
    }

    @Override
    protected void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);
        // int width = getWidth();
        // int height = getHeight();
        // g.setColor(java.awt.Color.GRAY);
        // g.fillRect(0, 0, width, height);
        drawables.forEach(d -> d.draw(g));
    }
}
