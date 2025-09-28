package com.mdr.simulation.tick;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class SimulationTicker extends Ticker {

    public static final SimulationTicker instance = new SimulationTicker(60);

    private SimulationTicker(int ticksPerSecond) {
        super(ticksPerSecond);
    }

    private List<Consumer<Long>> tickListeners = new ArrayList<>();

    public void addTickListener(Consumer<Long> listener) {
        tickListeners.add(listener);
    }

    public void removeTickListener(Consumer<Long> listener) {
        tickListeners.remove(listener);
    }

    @Override
    protected void onTick() {
        tickListeners.forEach(listener -> listener.accept(deltaTime));
    }

}
