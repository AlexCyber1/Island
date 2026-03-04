package com.javarush.forest.model;

import com.javarush.forest.animal.Animal;
import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

public class Location {

    @Getter
    private final List<Animal> animals = new ArrayList<>();

    @Getter
    private final List<Plant> plants = new ArrayList<>();


}
