package com.javarush.forest.animal;

import com.javarush.forest.model.Location;
import com.javarush.forest.model.Plant;

public abstract class Herbivore extends Animal {

    public Herbivore(double weight, double maxSatiety) {
        super(weight, maxSatiety);
    }

    @Override
    public void eat(Location location) {
        if (!alive) return;

        Plant plant = location.removePlant();

        if (plant != null) {
            currentSatiety = Math.min(maxSatiety,
                    currentSatiety + plant.getWeight());
        }
    }
}