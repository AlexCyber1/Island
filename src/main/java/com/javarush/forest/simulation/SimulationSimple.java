package com.javarush.forest.simulation;

import com.javarush.forest.animal.Animal;
import com.javarush.forest.animal.herbivore.*;
import com.javarush.forest.animal.predator.*;
import com.javarush.forest.config.ConfigSimulation;
import com.javarush.forest.model.Island;
import com.javarush.forest.model.Location;
import com.javarush.forest.model.Plant;
import lombok.extern.slf4j.Slf4j;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import java.util.function.Supplier;

@Slf4j
public class SimulationSimple {
    private final Island island;
    private final ConfigSimulation config;

    public SimulationSimple(ConfigSimulation config) {
        this.config = config;
        this.island = new Island(config.getIslandWidth(), config.getIslandHeight());
    }

    private void addAnimals(int count, Supplier<Animal> factory) {
        for (int i = 0; i < count; i++) {
            int x = ThreadLocalRandom.current().nextInt(config.getIslandWidth());
            int y = ThreadLocalRandom.current().nextInt(config.getIslandHeight());
            island.getLocation(x, y).addAnimal(factory.get());
        }
    }

    public void initialize() {
        addAnimals(config.getInitialBoar(), Boar::new);
        addAnimals(config.getInitialBuffalo(), Buffalo::new);
        addAnimals(config.getInitialCaterpillar(), Caterpillar::new);
        addAnimals(config.getInitialDeer(), Deer::new);
        addAnimals(config.getInitialDuck(), Duck::new);
        addAnimals(config.getInitialGoat(), Goat::new);
        addAnimals(config.getInitialHorse(), Horse::new);
        addAnimals(config.getInitialMouse(), Mouse::new);
        addAnimals(config.getInitialRabbit(), Rabbit::new);
        addAnimals(config.getInitialSheep(), Sheep::new);

        addAnimals(config.getInitialBears(), Bear::new);
        addAnimals(config.getInitialBoas(), Boa::new);
        addAnimals(config.getInitialEagles(), Eagle::new);
        addAnimals(config.getInitialFoxes(), Fox::new);
        addAnimals(config.getInitialWolves(), Wolf::new);

        for (int i = 0; i < island.getHeight(); i++) {
            for (int j = 0; j < island.getWidth(); j++) {
                Location location = new Location();
                for (int k = 0; k < 5; k++) {
                    location.addPlant(new Plant());
                }
            }
        }
        log.info("Initialization correct");
    }

    public void tick() {

        // растения
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Location location = island.getLocation(x, y);
                for (int i = 0; i < config.getPlantPerSell(); i++) {
                    location.addPlant(new Plant());
                }
            }
        }

        // животные
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Location location = island.getLocation(x, y);

                List<Animal> animals = List.copyOf(location.getAnimals());

                for (Animal animal : animals) {
                    if (!animal.isAlive()) continue;

                    animal.eat(location);
                    animal.move(island, x, y);
                    animal.reproduce(location);

                    animal.decreaseSatiety();
                }
            }
        }

        printStatistics();
    }

    public void printStatistics() {
        int plants = 0;

        Map<String, Integer> stats = new HashMap<>();

        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Location location = island.getLocation(x, y);

                // растения
                plants += location.getPlants().size();

                // животные
                for (Animal animal : location.getAnimals()) {
                    String name = animal.getClass().getSimpleName();
                    stats.put(name, stats.getOrDefault(name, 0) + 1);
                }
            }
        }

        log.info("--------------------Статистика:--------------------");
        stats.forEach((k, v) -> log.info("{}: {}", k, v));
        log.info("Растения: {}", plants);
    }


    public void run(int ticks) throws InterruptedException {
        for (int i = 0; i < ticks; i++) {
            log.info("Такт {}", i + 1);
            tick();
            Thread.sleep(1000);
        }

    }
}
