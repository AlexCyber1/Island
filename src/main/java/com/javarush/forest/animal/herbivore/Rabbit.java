package com.javarush.forest.animal.herbivore;

import com.javarush.forest.animal.Herbivore;

public class Rabbit extends Herbivore {

    public Rabbit() {
        super(2, 0.45);
        this.speed = 2;
    }
}