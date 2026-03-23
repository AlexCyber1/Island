package com.javarush.forest.animal.predator;

import com.javarush.forest.animal.Predator;
import com.javarush.forest.animal.herbivore.Deer;
import com.javarush.forest.animal.herbivore.Rabbit;
import lombok.extern.slf4j.Slf4j;

import java.util.Map;

@Slf4j
public class Wolf extends Predator {

    public Wolf() {
        super(50, 8);
        this.speed = 3;

        this.eatingProbabilities = Map.of(
                Deer.class, 15,
                Rabbit.class, 60
        );
    }
}
