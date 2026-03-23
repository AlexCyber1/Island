package com.javarush.forest.animal.predator;

import com.javarush.forest.animal.Predator;
import com.javarush.forest.animal.herbivore.Rabbit;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Slf4j
public class Eagle extends Predator {

    public Eagle() {
        super(6, 1);
        this.speed = 3;

        this.eatingProbabilities = Map.of(
                Rabbit.class, 90
        );
    }
}
