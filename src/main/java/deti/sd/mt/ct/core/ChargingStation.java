package deti.sd.mt.ct.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.concurrent.atomic.AtomicInteger;

public class ChargingStation {
    private static final Logger logger = LoggerFactory.getLogger(ChargingStation.class);
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(0);

    public final int id = ID_GENERATOR.getAndIncrement();

    private final int numPlugs;
    private int availablePlugs;
    private int availablePower;

    public ChargingStation(int numPlugs) {
        this.numPlugs = numPlugs;
        this.availablePlugs = numPlugs;
        this.availablePower = 100; // <- TODO: variable available power

        // DO NOT REMOVE THIS LOG
        // Must be the last instruction
        logger.info("New charging station with id:{} plugs:{} power:{}",
                this.id, numPlugs, availablePower);
    }

    public void useCharger(String vehicleId, int amountNeeded) {
        // DO NOT REMOVE THIS LOG
        // Must be the first instruction after enter the critical region
        logger.info(">| C:{} V:{} S:{} P:{} A:{}", this.id, vehicleId, availablePlugs, amountNeeded, this.availablePower);

        // 1. Wait for the necessary resources to be available
        // TODO: your code here
        //
        // DO NOT REMOVE THIS LOG
        // NOTE: Must be shown when waiting for the resources.
        logger.info(">< C:{} V:{} S:{} P:{} A:{}", this.id, vehicleId, availablePlugs, amountNeeded, this.availablePower);

        // 2. The resources are available, acquire them.
        // TODO: your code here
        //
        // DO NOT REMOVE THIS LOG
        // NOTE: Must be shown after acquiring the resources
        logger.info(">> C:{} V:{} S:{} P:{} A:{}", this.id, vehicleId, availablePlugs, amountNeeded, this.availablePower);


        // 3. Simulate charging
        // TODO: your code here


        // 4. Release the resources
        // TODO: your code here
        //
        // DO NOT REMOVE THIS LOG
        // NOTE: Must be shown after releasing the resources
        logger.info("<< C:{} V:{} S:{} P:{} A:{}", this.id, vehicleId, availablePlugs, amountNeeded, this.availablePower);
    }

    /// Returns the current available power
    public double getPowerLevel() {
        return availablePower;
    }
}
