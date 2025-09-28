package com.mdr.simulation.tick;

public abstract class Ticker implements Runnable {
    private int ticksPerSecond;
    private long tickIntervalNanos;
    private long lastTickTime;
    protected long deltaTime;
    private boolean isRunning;

    public Ticker(int ticksPerSecond) {
        this.ticksPerSecond = ticksPerSecond;
        this.tickIntervalNanos = 1_000_000_000L / ticksPerSecond;
        this.deltaTime = tickIntervalNanos / 1_000_000L;
        this.lastTickTime = System.nanoTime();
        this.isRunning = false;
    }

    public void setTicksPerSecond(int ticksPerSecond) {
        this.ticksPerSecond = ticksPerSecond;
        this.tickIntervalNanos = 1_000_000_000L / ticksPerSecond;
    }

    public void start() {
        isRunning = true;
        new Thread(this).start();
    }

    public void stop() {
        isRunning = false;
    }

    @Override
    public void run() {
        lastTickTime = System.nanoTime();
        while (isRunning) {
            long tickStart = System.nanoTime();
            onTick();
            long currentTime = System.nanoTime();
            long elapsedTime = currentTime - tickStart;
            long sleepTime = tickIntervalNanos - elapsedTime;
            deltaTime = (currentTime - lastTickTime) / 1_000_000L;
            // System.out.println("Delta time: " + deltaTime + " milliseconds");
            lastTickTime = currentTime;
            if (sleepTime > 0) {
                try {
                    // System.out.println("Sleeping for: " + sleepTime + " nanoseconds");
                    // System.out.println("Sleeping for: " + (sleepTime / 1_000_000L) + " milliseconds and " + (sleepTime % 1_000_000L) + " nanoseconds");
                    Thread.sleep(sleepTime / 1_000_000L, (int) (sleepTime % 1_000_000L));
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        }
    }

    protected abstract void onTick();
}
