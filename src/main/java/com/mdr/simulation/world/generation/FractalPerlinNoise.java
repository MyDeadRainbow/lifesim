package com.mdr.simulation.world.generation;

public class FractalPerlinNoise {
    NoiseLayer[] noiseLayers;
    double totalAmplitude = 0;

    public FractalPerlinNoise(NoiseLayer... noiseLayers) {
        this.noiseLayers = noiseLayers;
        for (NoiseLayer layer : noiseLayers) {
            totalAmplitude += layer.amplitude();
        }
    }

    public double generateHeight(int x, int y) {
        double height = 1;
        for (NoiseLayer layer : noiseLayers) {
            double noise = layer.noise().noise(x * layer.scale(), y * layer.scale());
            // noise = (1 + noise) / 2;
            height += (layer.transformer().transform(
                    layer.amplitude() * layer.noise().noise(x * layer.scale(), y * layer.scale())));
        }
        // height /= totalAmplitude;
        return Math.clamp(
            height / 2
        , 0, 1)
        ;
    }
}
