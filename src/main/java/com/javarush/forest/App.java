package com.javarush.forest;

import com.javarush.forest.config.ConfigSimulation;
import com.javarush.forest.simulation.MultithreadedSimulation;
import com.javarush.forest.simulation.SimulationSimple;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class App {

    private static final int SIMPLE_SIMULATION_TICKS = 10;

    public static void main(String[] args) {

        ConfigSimulation config = ConfigSimulation.builder()
                .islandWidth(20)
                .islandHeight(20)

                // травоядные
                .initialRabbit(50)
                .initialMouse(50)
                .initialDeer(20)
                .initialGoat(20)
                .initialSheep(20)
                .initialBoar(10)
                .initialBuffalo(5)
                .initialDuck(20)
                .initialCaterpillar(100)

                // хищники
                .initialWolves(5)
                .initialFoxes(5)
                .initialBears(2)
                .initialBoas(3)
                .initialEagles(5)

                .plantPerSell(3)
                .tickDurationMs(1000)
                .build();


        MultithreadedSimulation sim = new MultithreadedSimulation(config);

        sim.initialize();
        sim.start();

        try {
            Thread.sleep(10000); // 10 секунд работает
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        sim.stop();


//        SimulationSimple simulation = new SimulationSimple(config);
//        simulation.initialize();
//
//        log.info("Начало симуляции");
//
//        try {
//            simulation.run(SIMPLE_SIMULATION_TICKS);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }
//
//        try {
//            Thread.sleep(3000);
//        } catch (InterruptedException e) {
//            throw new RuntimeException(e);
//        }


        log.info("Работа Симуляции завершена!");

    }
}