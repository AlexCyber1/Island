package com.javarush.forest.model;

import lombok.Getter;

public class Island {

    @Getter
    private final int width;

    @Getter
    private final int height;
    private final Location[][] locations;

    public Island(int heigth, int width) {
        this.height = heigth;
        this.width = width;
        this.locations = new Location[heigth][width];
        for (int i = 0; i < heigth; i++) {
            for (int j = 0; j < width; j++) {
                locations[i][j] = new Location();
            }
        }
    }

    public Location getLocation(int x, int y) {
        if (x < 0 || x >= width || y < 0 || y >= height) {
            throw new IllegalArgumentException("Координаты выходят за остров");
        }
        return locations[y][x];
    }

}
