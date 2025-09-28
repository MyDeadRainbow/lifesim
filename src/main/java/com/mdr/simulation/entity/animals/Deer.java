package com.mdr.simulation.entity.animals;

import com.mdr.simulation.entity.Mob;
import com.mdr.simulation.entity.brain.Brain;

public class Deer extends Mob {
    public Deer(int x, int y) {
        super(x, y, 20, 20, new Brain());
    }
    
    @Override
    public void update(long deltaTime) {
        // System.out.println("Animal updated with deltaTime: " + deltaTime);
        x += 1;
        y += 1;
    }

    @Override
    public void draw(java.awt.Graphics g) {
        g.setColor(java.awt.Color.RED);
        g.fillRect(x - width / 2, y - height / 2, width, height);
    }
}
