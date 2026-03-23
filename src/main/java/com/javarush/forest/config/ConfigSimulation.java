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
    private int initialWolves;
    private int initialBears;
    private int initialRabbit;
    private int initialDeer;

    // Quantity plant behind 1 tact
    private int plantPerSell;

    // Duration (ms)
    private long tickDurationMs;

}
