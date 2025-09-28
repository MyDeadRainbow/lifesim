package com.mdr.simulation.world;

import com.mdr.simulation.world.generation.FractalPerlinNoise;
import com.mdr.simulation.world.generation.NoiseLayer;
import com.mdr.simulation.world.generation.PerlinNoise;
import com.mdr.ui.functions.Drawable;

import java.awt.Color;
import java.util.function.BiFunction;
import java.util.function.Function;

public class Terrain implements Drawable {
    private int width;
    private int height;
    private double[][] heightMap;
    private double[][] gradientMap;

    private TerrainType[][] terrainTypeMap;

    public Terrain(int width, int height) {
        this.width = width;
        this.height = height;
        this.heightMap = new double[width][height];
        this.gradientMap = new double[width][height];
        this.terrainTypeMap = new TerrainType[width][height];
        FractalPerlinNoise noise = new FractalPerlinNoise(
                new NoiseLayer(0.01, 1, new PerlinNoise(), (v) -> {
                    v = 1 - Math.abs(v);
                    v = Math.pow(v, 10);
                    return v;
                })
                ,
                new NoiseLayer(0.05, 1, new PerlinNoise(), (v) -> v)
                ,
                new NoiseLayer(0.1, 0.5, new PerlinNoise(), (v) -> v)
                // ,
                // new NoiseLayer(0.1, 0.5, new PerlinNoise(), (v) -> {
                //     v = 1 - Math.abs(v);
                //     v = Math.pow(v, 10);
                //     return -v;
                // })
                );
        double max = 0;
        double min = 100;
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                heightMap[x][y] = noise.generateHeight(x, y);
                if (heightMap[x][y] > max) {
                    max = heightMap[x][y];
                }
                if (heightMap[x][y] < min) {
                    min = heightMap[x][y];
                }
            }
        }
        double minGradient = 100;
        double maxGradient = 0;
        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                if (x == 0 || x == width - 1 || y == 0 || y == height - 1) {
                    gradientMap[x][y] = 1;
                } else {
                    double dx = (heightMap[x + 1][y] - heightMap[x - 1][y]) / 2;
                    double dy = (heightMap[x][y + 1] - heightMap[x][y - 1]) / 2;
                    gradientMap[x][y] = Math.sqrt(dx * dx + dy * dy);
                    if (gradientMap[x][y] > maxGradient) {
                        maxGradient = gradientMap[x][y];
                    }
                    if (gradientMap[x][y] < minGradient) {
                        minGradient = gradientMap[x][y];
                    }
                    // double dx = (heightMap[x + 1][y] - heightMap[x - 1][y]);
                    // double dy = (heightMap[x][y + 1] - heightMap[x][y - 1]);
                    // gradientMap[x][y] = (dx + dy) / 2;
                }
            }
        }
        System.out.println("Heightmap generated. Min: " + min + ", Max: " + max);
        System.out.println("Gradientmap generated. Min: " + minGradient + ", Max: " + maxGradient);

        for (int x = 0; x < width; x++) {
            for (int y = 0; y < height; y++) {
                // heightMap[x][y] = (heightMap[x][y] - min) / (max - min);
                // gradientMap[x][y] = (gradientMap[x][y] - minGradient) / (maxGradient -
                // minGradient);
                terrainTypeMap[x][y] = TerrainType.getType(heightMap[x][y], gradientMap[x][y]);
            }
        }

        // Erosion erosion = new Erosion(heightMap);
        // SimulationTicker.instance.addTickListener(_ -> {
        // erosion.applyErosion(1);
        // });
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    @Override
    public void draw(java.awt.Graphics g) {
        double zoom = 1;
        for (int x = 0; x < width/zoom; x++) {
            for (int y = 0; y < height/zoom; y++) {
                    for (int zx = 0; zx < zoom; zx++) {
                    for (int zy = 0; zy < zoom; zy++) {
                        // int gray = (int) ((heightMap[x][y]) * 255);
                        // gray = Math.max(0, Math.min(255, gray));
                        // int blue = (int) (gradientMap[x][y] * 255 * 5);
                        // blue = Math.max(0, Math.min(255, blue));
                        // g.setColor(new java.awt.Color(Math.max(gray - blue, 0), Math.max(gray - blue,
                        // 0), gray));
                        // g.fillRect((int)(x*zoom)+zx, (int)(y*zoom)+zy, 1, 1);

                        Color color = TerrainType.getColor(heightMap[x][y], gradientMap[x][y]);
                        // color = new Color(
                        //         Math.max(0, Math.min(255, color.getRed() - (int) (gradientMap[x][y] * 255 * 25))),
                        //         Math.max(0, Math.min(255, color.getGreen() - (int) (gradientMap[x][y] * 255 * 25))),
                        //         Math.max(0, Math.min(255, color.getBlue() - (int) (gradientMap[x][y] * 255 * 25))));
                        g.setColor(color);
                        g.fillRect((int)(x * zoom)
                        +zx 
                        , (int)(y * zoom)
                        +zy
                        , 1, 1);
                    }
                }
            }
            // for (int y = 0; y < height; y++) {
            //     // int gray = (int) ((heightMap[x][y]) * 255);
            //     // gray = Math.max(0, Math.min(255, gray));
            //     // int blue = (int) (gradientMap[x][y] * 255 * 5);
            //     // blue = Math.max(0, Math.min(255, blue));
            //     // g.setColor(new java.awt.Color(Math.max(gray - blue, 0), Math.max(gray - blue,
            //     // 0), gray));
            //     // g.fillRect(x, y, 1, 1);

            //     Color color = TerrainType.getColor(heightMap[x][y], gradientMap[x][y]);
            //     // color = new Color(
            //     //         Math.max(0, Math.min(255, color.getRed() - (int) (gradientMap[x][y] * 255 * 25))),
            //     //         Math.max(0, Math.min(255, color.getGreen() - (int) (gradientMap[x][y] * 255 * 25))),
            //     //         Math.max(0, Math.min(255, color.getBlue() - (int) (gradientMap[x][y] * 255 * 25))));
            //     g.setColor(color);
            //     g.fillRect(x, y, 1, 1);
            // }
        }
        // g.setColor(java.awt.Color.GREEN);
        // g.fillRect(0, 0, width, height);
    }

    @Override
    public int getZIndex() {
        return 0;
    }
}

enum TerrainType {
    DEEP_WATER(0, 0.2, 0, 0.1, new Color(0, 0, 128)),
    SHALLOW_WATER(0.2, 0.4, 0, 0.1, new Color(0, 0, 200)),
    BEACH(0.4, 0.45, 0, 0.1, new Color(240, 240, 64)),
    LOW_LAND(0.45, 0.7, 0, 0.3, new Color(32, 180, 0)),
    HIGH_LAND(0.7, 0.8, 0, 0.5, new Color(50, 160, 0)),
    MOUNTAIN(0.8, 0.9, 0.2, 1.0, new Color(128, 128, 128)),
    SNOWY_MOUNTAIN(0.9, 1.0, 0.5, 1.0, new Color(255, 255, 255));

    // private BiFunction<Double, Double, Color> colorFunction;
    private final double minHeight;
    private final double maxHeight;
    private final double minGradient;
    private final double maxGradient;
    private final Color color;

    TerrainType(double minHeight, double maxHeight, double minGradient, double maxGradient, Color color) {
        this.minHeight = minHeight;
        this.maxHeight = maxHeight;
        this.minGradient = minGradient;
        this.maxGradient = maxGradient;
        this.color = color;
    }

    public Color getColor() {
        return color;
    }

    public static TerrainType getType(double height, double gradient) {
        TerrainType result = null;
        for (TerrainType type : TerrainType.values()) {
            // if (gradient >= type.minGradient && gradient <= type.maxGradient) {
            // return type;
            // }
            if ((height >= type.minHeight && height <= type.maxHeight)) {
                result = type;
            }
        }
        if (result != DEEP_WATER && result != SHALLOW_WATER) {
            if (gradient < MOUNTAIN.maxGradient && gradient > MOUNTAIN.minGradient) {
                result = MOUNTAIN;
            }
        }
        if (result != null) {
            return result;
        }
        // for (TerrainType type : TerrainType.values()) {
        //     // if (gradient >= type.minGradient && gradient <= type.maxGradient) {
        //     // return type;
        //     // }
        //     if ((gradient >= type.minGradient && gradient <= type.maxGradient)) {
        //         result = type;
        //     }
        // }
        return result; // or throw an exception
    }

    public static Color getColor(double height, double gradient) {
        Color color = TerrainType.getType(height, gradient).getColor();
        color = new Color(
                        Math.max(0, Math.min(255, color.getRed() - (int) (gradient * 255 * 25))),
                        Math.max(0, Math.min(255, color.getGreen() - (int) (gradient * 255 * 25))),
                        Math.max(0, Math.min(255, color.getBlue() - (int) (gradient * 255 * 25))));
        return color;
    }

}