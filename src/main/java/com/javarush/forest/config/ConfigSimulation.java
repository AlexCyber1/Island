package com.javarush.forest.config;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ConfigSimulation {

    // Island size
    private int islandWidth;
    private int islandHeight;

    // Populations
    private int initialBoar;
    private int initialBuffalo;
    private int initialCaterpillar;
    private int initialDeer;
    private int initialDuck;
    private int initialGoat;
    private int initialHorse;
    private int initialMouse;
    private int initialRabbit;
    private int initialSheep;

    private int initialBears;
    private int initialBoas;
    private int initialEagles;
    private int initialFoxes;
    private int initialWolves;

    // Quantity plant behind 1 tact
    private int plantPerSell;

    // Duration (ms)
    private long tickDurationMs;

}
