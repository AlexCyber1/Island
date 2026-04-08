package com.javarush.forest.animal;

import com.javarush.forest.model.Location;

import java.util.concurrent.ThreadLocalRandom;

public abstract class Predator extends Animal {

    public Predator(double weight, double maxSatiety) {
        super(weight, maxSatiety);
    }

    @Override
    public void eat(Location location) {
        if (!alive) return;

        for (Animal prey : location.getAnimals()) {
            if (prey == this || !prey.isAlive()) continue;

            Integer probability = eatingProbabilities.get(prey.getClass());

            if (probability != null &&
                    ThreadLocalRandom.current().nextInt(100) < probability) {

                prey.die();
                location.removeAnimal(prey);

                currentSatiety = Math.min(maxSatiety,
                        currentSatiety + prey.getWeight());

                return;
            }
        }
    }
}