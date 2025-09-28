package com.mdr.simulation.world.generation;

import com.mdr.simulation.functions.Transformer;

public record NoiseLayer(double scale, double amplitude, PerlinNoise noise, Transformer transformer) {
}