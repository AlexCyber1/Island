package com.javarush.forest.animal.herbivore;

import com.javarush.forest.animal.Animal;
import com.javarush.forest.animal.Herbivore;
import com.javarush.forest.model.Location;

import java.util.concurrent.ThreadLocalRandom;

public class Duck extends Herbivore {

    public Duck() {
        super(1, 0.15);
        this.speed = 4;
    }

    @Override
    public void eat(Location location) {
        if (!alive) return;
        for (Animal animal : location.getAnimals()) {
            if (animal instanceof Caterpillar && animal.isAlive()) {
                if (ThreadLocalRandom.current().nextInt(100) < 90) {
                    animal.die();
                    location.removeAnimal(animal);

                    currentSatiety = Math.min(maxSatiety,
                            currentSatiety + animal.getWeight());
                    return;
                }
            }
        }
        super.eat(location);
    }
}