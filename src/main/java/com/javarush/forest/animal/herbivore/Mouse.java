package com.javarush.forest.animal.herbivore;

import com.javarush.forest.animal.Herbivore;

public class Mouse extends Herbivore {

    public Mouse() {
        super(0.05, 0.01);
        this.speed = 1;
    }
}
