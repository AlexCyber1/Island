package com.javarush.forest.model;

import com.javarush.forest.animal.Animal;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class Location {

    @Getter
    private final List<Animal> animals = new CopyOnWriteArrayList<>();
    @Getter
    private final List<Plant> plants = new ArrayList<>();

    public synchronized void addAnimal(Animal animal) {
        animals.add(animal);
        animal.setCurrentLocation(this);
    }

    public synchronized void removeAnimal(Animal animal) {
        animals.remove(animal);
        animal.setCurrentLocation(null);
    }

    public synchronized void addPlant(Plant plant) {
        plants.add(plant);
    }

    public synchronized Plant removePlant() {
        if (!plants.isEmpty()) {
            return plants.remove(plants.size() - 1);
        }
        return null;
    }



}
