package com.javarush.forest.animal;

import com.javarush.forest.model.Island;
import com.javarush.forest.model.Location;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Data
@NoArgsConstructor
@Slf4j
public abstract class Animal {
    protected double weight;
    protected double maxSatiety;
    protected double currentSatiety;
    protected boolean alive = true;
    protected int speed = 1;

    // Map probability eating
    protected Map<Class<? extends Animal>, Integer> eatingProbability;

    public Animal(double weight, double maxSatiety, double currentSatiety) {
        this.weight = weight;
        this.maxSatiety = maxSatiety;
        this.currentSatiety = currentSatiety;
    }

    // eat, move, reproduce
    public abstract void eat(Location location);

    public abstract void move(Island island, int currectX, int currectY);

    public abstract void reproduce(Location location);

    public void die() {
        this.alive = false;
    }

}
