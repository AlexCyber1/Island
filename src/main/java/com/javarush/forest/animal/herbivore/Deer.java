package com.javarush.forest.animal.herbivore;

import com.javarush.forest.animal.Animal;
import com.javarush.forest.animal.Herbivore;
import com.javarush.forest.model.Island;
import com.javarush.forest.model.Location;
import com.javarush.forest.model.Plant;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class Deer extends Herbivore {

    public Deer() {
        super(170, 50);
        this.speed = 4;
    }
}
