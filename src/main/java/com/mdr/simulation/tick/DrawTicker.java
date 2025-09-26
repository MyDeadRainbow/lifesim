package com.mdr.simulation.tick;

import java.util.ArrayList;
import java.util.List;

import com.mdr.ui.functions.Drawable;

public class DrawTicker extends Ticker {
    public DrawTicker(int ticksPerSecond) {
        super(ticksPerSecond);
    }

    private List<Runnable> tickListeners = new ArrayList<>();

    public void addTickListener(Runnable listener) {
        tickListeners.add(listener);
    }

    @Override
    protected void onTick() {
        tickListeners.forEach(Runnable::run);
    }
    
}
