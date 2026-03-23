package com.javarush.forest.animal.herbivore;

import com.javarush.forest.animal.Herbivore;

public class Duck extends Herbivore {

    public Duck() {
        super(1, 0.15);
        this.speed = 4;
    }
}