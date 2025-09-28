package com.mdr.simulation.world.generation;

public class Erosion {
    private double[][] heightMap;

    public Erosion(double[][] heightMap) {
        this.heightMap = heightMap;
    }

    public void applyErosion(int iterations) {
        // Simple erosion algorithm
        for (int i = 0; i < iterations; i++) {
            for (int x = 1; x < heightMap.length - 1; x++) {
                for (int y = 1; y < heightMap[0].length - 1; y++) {
                    Droplet droplet = new Droplet(x, y);
                    // follow the steepest descent
                    double currentHeight = heightMap[x][y];
                    double gradientX = (heightMap[x + 1][y] - heightMap[x - 1][y]) / 2;
                    double gradientY = (heightMap[x][y + 1] - heightMap[x][y - 1]) / 2;

                    // while (droplet.water > 0 && droplet.x > 0 && droplet.x < heightMap.length - 1 && droplet.y > 0
                    //         && droplet.y < heightMap[0].length - 1) {
                    for (int j = 0; j < 10 && droplet.x > 0 && droplet.x < heightMap.length - 1 && droplet.y > 0
                            && droplet.y < heightMap[0].length - 1 ; j++) {
                        // double newHeight = heightMap[droplet.x][droplet.y];
                        // if (newHeight >= currentHeight) {
                        // break; // Stop if we reach a local minimum
                        // }
                        // currentHeight = newHeight;

                        gradientX = (heightMap[droplet.x + 1][droplet.y] - heightMap[droplet.x - 1][droplet.y]) / 2;
                        gradientY = (heightMap[droplet.x][droplet.y + 1] - heightMap[droplet.x][droplet.y - 1]) / 2;

                        // Move droplet in the direction of the steepest descent
                        if (Math.abs(gradientX) > Math.abs(gradientY)) {
                            double sedimentConsumed = Math.min(0.001, Math.min(1.0, droplet.water));
                            droplet.sediment = Math.min(droplet.sediment + sedimentConsumed,//Math.abs(gradientX) * 0.1,
                                    Math.min(1.0, droplet.water));
                            heightMap[droplet.x][droplet.y] -= sedimentConsumed;
                            droplet.x += (gradientX > 0) ? 1 : -1;

                        } else {
                            double sedimentConsumed = Math.min(0.001, Math.min(1.0, droplet.water));

                            droplet.sediment = Math.min(droplet.sediment + sedimentConsumed,//+ Math.abs(gradientY) * 0.1,
                                    Math.min(1.0, droplet.water));
                            heightMap[droplet.x][droplet.y] -= sedimentConsumed;

                            droplet.y += (gradientY > 0) ? 1 : -1;
                        }
                        droplet.water -= droplet.sediment;
                        if (droplet.water <= 0.01) {
                            droplet.water = 0;
                            heightMap[droplet.x][droplet.y] += droplet.sediment;
                            break;
                        }
                    }

                    // double average = (heightMap[x - 1][y] +
                    // heightMap[x + 1][y] +
                    // heightMap[x][y - 1] +
                    // heightMap[x][y + 1]) / 4;
                    // heightMap[x][y] = (heightMap[x][y] + average) / 2;
                }
            }
        }
    }

    public double[][] getHeightMap() {
        return heightMap;
    }

    class Droplet {
        int x, y;
        double water;
        double sediment;

        public Droplet(int x, int y) {
            this.x = x;
            this.y = y;
            this.water = 1.0;
            this.sediment = 0.0;
        }
    }
}
