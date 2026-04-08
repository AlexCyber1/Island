package com.javarush.forest.simulation;

import com.javarush.forest.animal.Animal;
import com.javarush.forest.animal.herbivore.*;
import com.javarush.forest.animal.predator.*;
import com.javarush.forest.config.ConfigSimulation;
import com.javarush.forest.model.Island;
import com.javarush.forest.model.Location;
import com.javarush.forest.model.Plant;
import lombok.extern.slf4j.Slf4j;

import java.util.*;
import java.util.concurrent.*;
import java.util.function.Supplier;

@Slf4j
public class MultithreadedSimulation {

    private static final int CORE_POOL_SIZE = 1;
    private static final int THREADS = 10;

    private final Island island;
    private final ConfigSimulation config;

    private final ScheduledExecutorService scheduler =
            Executors.newScheduledThreadPool(CORE_POOL_SIZE);

    private final ExecutorService workerPool =
            Executors.newFixedThreadPool(THREADS);

    private volatile boolean running = false;
    private ScheduledFuture<?> scheduledTask;

    public MultithreadedSimulation(ConfigSimulation config) {
        this.island = new Island(config.getIslandWidth(), config.getIslandHeight());
        this.config = config;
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

        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Location location = island.getLocation(x, y);
                for (int i = 0; i < 5; i++) {
                    location.addPlant(new Plant());
                }
            }
        }

        log.info("Initialization correct");
    }

    private void tick() {
        if (!running) return;

        try {
            growPlants();
            processAnimals();
            printStatistics();
        } catch (Exception e) {
            log.error("Ошибка в tick()", e);
        }
    }

    private void growPlants() {
        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Location location = island.getLocation(x, y);
                for (int i = 0; i < config.getPlantPerSell(); i++) {
                    location.addPlant(new Plant());
                }
            }
        }
    }

    private void processAnimals() throws InterruptedException {
        List<Callable<Void>> tasks = new ArrayList<>();

        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {

                Location location = island.getLocation(x, y);

                List<Animal> animals = List.copyOf(location.getAnimals());

                int finalX = x;
                int finalY = y;

                for (Animal animal : animals) {
                    if (animal == null || !animal.isAlive()) continue;

                    Location currentLocation = location;

                    tasks.add(() -> {
                        try {
                            animal.eat(currentLocation);
                            animal.move(island, finalX, finalY);
                            animal.reproduce(currentLocation);
                            animal.decreaseSatiety();
                        } catch (Exception e) {
                            log.error("Ошибка у животного {}", animal.getClass().getSimpleName(), e);
                        }
                        return null;
                    });
                }
            }
        }

        if (!tasks.isEmpty()) {
            List<Future<Void>> futures = workerPool.invokeAll(tasks);

            for (Future<Void> f : futures) {
                try {
                    f.get();
                } catch (ExecutionException e) {
                    log.error("Ошибка в задаче", e.getCause());
                }
            }
        }
    }

    public void printStatistics() {
        int plants = 0;
        Map<String, Integer> stats = new HashMap<>();

        for (int y = 0; y < island.getHeight(); y++) {
            for (int x = 0; x < island.getWidth(); x++) {
                Location location = island.getLocation(x, y);

                plants += location.getPlants().size();

                for (Animal animal : location.getAnimals()) {
                    if (animal == null) continue;

                    String name = animal.getClass().getSimpleName();
                    stats.put(name, stats.getOrDefault(name, 0) + 1);
                }
            }
        }

        log.info("----- Статистика -----");
        stats.forEach((k, v) -> log.info("{}: {}", k, v));
        log.info("Plants: {}", plants);
    }

    public void start() {
        if (running) return;

        running = true;

        scheduledTask = scheduler.scheduleAtFixedRate(
                this::tick,
                0,
                config.getTickDurationMs(),
                TimeUnit.MILLISECONDS
        );
    }

    public void stop() {
        running = false;

        if (scheduledTask != null) {
            scheduledTask.cancel(false);
        }

        scheduler.shutdown();

        workerPool.shutdown();

        try {
            scheduler.awaitTermination(5, TimeUnit.SECONDS);
            workerPool.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        log.info("Simulation stopped");
    }
}