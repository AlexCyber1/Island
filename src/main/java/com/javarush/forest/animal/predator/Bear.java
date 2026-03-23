package com.javarush.forest.animal.predator;

import com.javarush.forest.animal.Predator;
import com.javarush.forest.animal.herbivore.Deer;
import com.javarush.forest.animal.herbivore.Rabbit;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Slf4j
public class Bear extends Predator {

    public Bear() {
        super(500, 80);
        this.speed = 2;

        this.eatingProbabilities = Map.of(
                Deer.class, 80,
                Rabbit.class, 80
        );
    }
}
