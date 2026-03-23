package com.javarush.forest.simulation;

import com.javarush.forest.animal.Animal;
import com.javarush.forest.animal.herbivore.Deer;
import com.javarush.forest.animal.herbivore.Rabbit;
import com.javarush.forest.animal.predator.Bear;
import com.javarush.forest.animal.predator.Wolf;
import com.javarush.forest.config.ConfigSimulation;
import com.javarush.forest.model.Island;
import com.javarush.forest.model.Location;
import com.javarush.forest.model.Plant;
import lombok.extern.slf4j.Slf4j;

import java.util.List;
import java.util.concurrent.ThreadLocalRandom;

@Slf4j
public class SimulationSimple {
    private final Island island;
    private final ConfigSimulation config;

    public SimulationSimple(ConfigSimulation config) {
        this.config = config;
        this.island = new Island(config.getIslandWidth(), config.getIslandHeight());
    }

    public void initialize() {
        for (int i = 0; i < config.getInitialWolves(); i++) {
            int x = ThreadLocalRandom.current().nextInt(config.getIslandWidth());
            int y = ThreadLocalRandom.current().nextInt(config.getIslandHeight());
            Wolf wolf = new Wolf();
            island.getLocation(x, y).addAnimal(wolf);
        }

        for (int i = 0; i < config.getInitialBears(); i++) {
            int x = ThreadLocalRandom.current().nextInt(config.getIslandWidth());
            int y = ThreadLocalRandom.current().nextInt(config.getIslandHeight());
            Bear bear = new Bear();
            island.getLocation(x, y).addAnimal(bear);
        }

        for (int i = 0; i < config.getInitialRabbit(); i++) {
            int x = ThreadLocalRandom.current().nextInt(config.getIslandWidth());
            int y = ThreadLocalRandom.current().nextInt(config.getIslandHeight());
            Rabbit rabbit = new Rabbit();
            island.getLocation(x, y).addAnimal(rabbit);
        }

        for (int i = 0; i < config.getInitialDeer(); i++) {
            int x = ThreadLocalRandom.current().nextInt(config.getIslandWidth());
            int y = ThreadLocalRandom.current().nextInt(config.getIslandHeight());
            Deer deer = new Deer();
            island.getLocation(x, y).addAnimal(deer);
        }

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
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Location location = new Location();
                for (int i = 0; i < config.getPlantPerSell(); i++) {
                    location.addPlant(new Plant());
                }
            }
        }
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Location location = island.getLocation(x, y);
                List<Animal> animals = List.copyOf(location.getAnimals());
                for (Animal animal : animals) {
                    if (!animal.isAlive()) {
                        continue;
                    }
                    animal.eat(location);
                    animal.move(island, x, y);
                    animal.reproduce(location);
                    // Уменьшить сытость
                    animal.setCurrentSatiety(animal.getCurrentSatiety() - 1);
                    if (animal.getCurrentSatiety() <= 0) {
                        animal.die();
                        location.removeAnimal(animal);
                    }
                }
            }
        }
        printStatistics();
    }

    public void printStatistics() {
        int wolves = 0;
        int rabbit = 0;
        int deer = 0;
        int plants = 0;
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Location location = island.getLocation(x, y);
                for (Animal animal : location.getAnimals()) {
                    if (animal instanceof Wolf) {
                        wolves++;
                    }
                    if (animal instanceof Rabbit) {
                        rabbit++;
                    }
                    if (animal instanceof Deer) {
                        deer++;
                    }
                    plants += location.getPlants().size();
                }
            }
            log.info("Статистика: Волки={}, Кролики={}, Олени={}, Растения={}", wolves, rabbit, deer, plants);
        }
    }

    /**
     * В методе используется число ticks
     *
     * @param ticks - число тактов симуляции
     * @throws InterruptedException - возможное исключение
     */
    public void run(int ticks) throws InterruptedException {
        for (int i = 0; i < ticks; i++) {
            log.info("Такт {}", i + 1);
            tick();
            Thread.sleep(1000); // todo магическое число
        }

    }

    public static void main(String[] args) throws InterruptedException {
        ConfigSimulation simulationConfig = ConfigSimulation.builder()
                .islandWidth(5)
                .islandHeight(5)
                .initialWolves(2)
                .initialRabbit(10)
                .initialDeer(5)
                .plantPerSell(1)
                .build();
        SimulationSimple simpleSimulation = new SimulationSimple(simulationConfig);
        simpleSimulation.initialize();
        simpleSimulation.run(10);
    }


}
