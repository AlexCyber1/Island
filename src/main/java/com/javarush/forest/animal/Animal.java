package com.javarush.forest.animal;

import com.javarush.forest.model.Island;
import com.javarush.forest.model.Location;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.reflect.InvocationTargetException;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;

@Data
@NoArgsConstructor
public abstract class Animal {

    private static final int CHANCE_OF_REPRODUCTION = 30;
    private static final double HUNGER_RATE = 0.1;

    protected double weight;
    protected double maxSatiety;
    protected double currentSatiety;

    protected boolean alive = true;
    protected int speed = 1;

    protected int maxCountPerCell = 50;

    protected volatile Location currentLocation;

    protected Map<Class<? extends Animal>, Integer> eatingProbabilities;

    public Animal(double weight, double maxSatiety) {
        this.weight = weight;
        this.maxSatiety = maxSatiety;
        this.currentSatiety = maxSatiety;
    }


    public abstract void eat(Location location);


    public void move(Island island, int currentX, int currentY) {
        if (!alive || speed == 0 || currentLocation == null) return;

        int steps = ThreadLocalRandom.current().nextInt(speed + 1);

        for (int i = 0; i < steps; i++) {
            int direction = ThreadLocalRandom.current().nextInt(4);

            int newX = currentX;
            int newY = currentY;

            switch (direction) {
                case 0 -> newY = Math.max(0, currentY - 1);
                case 1 -> newX = Math.min(island.getWidth() - 1, currentX + 1);
                case 2 -> newY = Math.min(island.getHeight() - 1, currentY + 1);
                case 3 -> newX = Math.max(0, currentX - 1);
            }

            Location newLocation = island.getLocation(newX, newY);

            currentLocation.removeAnimal(this);
            newLocation.addAnimal(this);

            currentX = newX;
            currentY = newY;
        }
    }


    public void reproduce(Location location) {
        if (!alive) return;

        long sameSpecies = location.getAnimals().stream()
                .filter(a -> a.getClass() == this.getClass() && a.isAlive())
                .count();

        if (sameSpecies >= maxCountPerCell) return;

        if (sameSpecies > 1 &&
                ThreadLocalRandom.current().nextInt(100) < CHANCE_OF_REPRODUCTION) {

            try {
                Animal baby = this.getClass().getDeclaredConstructor().newInstance();
                baby.setCurrentSatiety(baby.getMaxSatiety() / 2);
                location.addAnimal(baby);

            } catch (InstantiationException |
                     IllegalAccessException |
                     InvocationTargetException |
                     NoSuchMethodException e) {
                throw new RuntimeException(e);
            }
        }
    }


    public void decreaseSatiety() {
        currentSatiety -= HUNGER_RATE;
        if (currentSatiety <= 0) {
            die();
            if (currentLocation != null) {
                currentLocation.removeAnimal(this);
            }
        }
    }

    public void die() {
        this.alive = false;
    }
}