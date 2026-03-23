package com.javarush.forest.animal.predator;

import com.javarush.forest.animal.Predator;
import com.javarush.forest.animal.herbivore.Rabbit;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Slf4j
public class Boa extends Predator {

    public Boa() {
        super(15, 3);
        this.speed = 1;

        this.eatingProbabilities = Map.of(
                Rabbit.class, 20
        );
    }
}
