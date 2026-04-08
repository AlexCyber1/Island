package com.javarush.forest.animal.herbivore;

import com.javarush.forest.animal.Animal;
import com.javarush.forest.animal.Herbivore;
import com.javarush.forest.model.Location;

import java.util.concurrent.ThreadLocalRandom;

public class Boar extends Herbivore {

    public Boar() {
        super(400, 50);
        this.speed = 2;
    }

    @Override
    public void eat(Location location) {
        if (!alive) return;

        for (Animal animal : location.getAnimals()) {
            if (!animal.isAlive()) continue;

            if (animal instanceof Mouse) {
                if (ThreadLocalRandom.current().nextInt(100) < 50) {
                    animal.die();
                    location.removeAnimal(animal);

                    currentSatiety = Math.min(maxSatiety,
                            currentSatiety + animal.getWeight());
                    return;
                }
            }

            if (animal instanceof Caterpillar) {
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
