package deti.sd.mt.ct.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

import java.util.concurrent.atomic.AtomicInteger;

import deti.sd.mt.ct.core.ChargingStation;
import deti.sd.mt.ct.model.Direction;
import deti.sd.mt.ct.model.MoveType;

public class Intersection {
    private static final Logger logger = LoggerFactory.getLogger(Intersection.class);
    private static final AtomicInteger ID_GENERATOR = new AtomicInteger(0);

    public final int id = ID_GENERATOR.getAndIncrement();

    /// Contains the number of vehicle inside the intersection.
    private AtomicInteger entryCount = new AtomicInteger(0);
    private ChargingStation station = null;

    public Intersection(){
        // TODO: your code here
    }

    /// A vehicle must call this function to enter the intersection.
    ///
    /// YOU MUST USE THIS FUNCTION
    public void enter(Direction entry, MoveType move, String vehicleId) {
        // DO NOT REMOVE THIS LOG
        // Must be the first instruction.
        logger.info(">| I:{} (?) V:{} E:{}, M:{}", this.id, vehicleId, entry, move);

        int n = -1;

        // 1. Try to enter the intersection, must wait if not available
        // TODO: your code here
        // NOTE: once you acquire the entry resource, increment the number of
        // vehicles in the intersection and log the event (i.e.,`entryCount`).
        n = entryCount.incrementAndGet();
        logger.info(">< I:{} ({}) V:{} E:{}, M:{}", this.id, n, vehicleId, entry, move);

        // 2. Try to acquire the necessary resources to traverse the intersection
        // NOTE: The traversing simulation is done by the vehicle.
        // TODO: your code here


        // DO NOT REMOVE THIS LOG
        // Must be the last instruction of the enter function.
        // It signals that the vehicle has the resources to traverse the intersection.
        logger.info(">> I:{} ({}) V:{} E:{}, M:{}", this.id, n, vehicleId, entry, move);
    }

    /// A vehicle must call this function to exit the intersection.
    ///
    /// YOU MUST USE THIS FUNCTION
    public void exit(Direction entry, MoveType move, String vehicleId) {

        // TODO: your code here

        // DO NOT REMOVE THIS LOG AND DECREMENT
        // Must be the last instructions of the exit function.
        int n = entryCount.decrementAndGet();
        logger.info("<< I:{} ({}) V:{} E:{}, M:{}", this.id, n, vehicleId, entry, move);
    }

    /// Sets the charging stations for this intersection.
    public void setChargingStation(ChargingStation station) {
        this.station = station;
        logger.info("Intersection {} now has charging station {}", id, station.id);
    }

    /// Returns the charging stations of this intersection.
    public ChargingStation getChargingStation() {
        return station;
    }

    /// Check if this intersection has a charging station.
    public boolean hasChargingStation() {
        return station != null;
    }
}
