package com.javarush.forest.animal;


import com.javarush.forest.model.Island;
import com.javarush.forest.model.Location;
import com.javarush.forest.model.Plant;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Deer extends Animal {

    @Override
    public void eat(Location location) {
        if (!alive) {
            return;
        }
        Plant plant = location.removePlant();
        if (plant != null) {
            currentSatiety = Math.min(currentSatiety, currentSatiety + plant.getWeight());
            log.debug("Deer eating");
        }
    }

    @Override
    public void move(Island island, int currectX, int currectY) {

    }

    @Override
    public void reproduce(Location location) {

    }
}
