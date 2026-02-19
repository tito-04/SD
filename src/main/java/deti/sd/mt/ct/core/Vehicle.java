package deti.sd.mt.ct.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.atomic.AtomicInteger;

import deti.sd.mt.ct.core.Intersection;
import deti.sd.mt.ct.model.Direction;
import deti.sd.mt.ct.model.MoveType;
import deti.sd.mt.ct.model.Coordinate;

public class Vehicle implements Runnable {
    private static final Logger logger = LoggerFactory.getLogger(Vehicle.class);
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(0);

    public final String id = "Vehicle-" + ID_GENERATOR.getAndIncrement();

    private final int numSteps;
    private final CityMap map;
    private int step;
    private int battery;

    public Vehicle(int numSteps, Intersection start, CityMap map) {
        this.numSteps = numSteps;
        this.map = map;
        this.step = 0;
        this.battery = 100;

        // TODO: your code here

        // DO NOT REMOVE THIS LOG
        // Must be the last instruction.
        logger.info("New vehicle with id '{}' at intersection {}", id, start.id);
    }

    @Override
    public void run() {
        // DO NOT REMOVE THIS LOG
        // Must be the first instruction.
        logger.info("Vehicle with id '{}' has started", id);

        while ((step < numSteps) && (battery > 0) ){
            // DO NOT REMOVE THIS LOG
            // Must be the first instruction of the while loop.
            logger.info("SoS ({}) P:{}", step+1, battery);

            // TODO: your code here

            // DO NOT REMOVE THIS LOG AND INCREMENT
            // Must be the last instructions of the while loop.
            logger.info("EoS ({}) P:{}", step+1, battery);
            step = step + 1;
        }// end while (steps and battery)
    }

}
