package com.javarush.forest.animal.predator;

import com.javarush.forest.animal.Predator;
import com.javarush.forest.animal.herbivore.Rabbit;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Slf4j
public class Fox extends Predator {

    public Fox() {
        super(8, 2);
        this.speed = 2;

        this.eatingProbabilities = Map.of(
                Rabbit.class, 70
        );
    }
}