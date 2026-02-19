package deti.sd.mt.ct.core;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.ArrayList;
import java.util.List;

import deti.sd.mt.ct.model.Coordinate;

public class CityMap {
    private static final Logger logger = LoggerFactory.getLogger(CityMap.class);

    private final int rows;
    private final int cols;

    private final List<Intersection> grid = new ArrayList<>();

    public CityMap(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;

        for (int i = 0; i < rows * cols; i++){
            grid.add(new Intersection());
        }// end for

        // DO NOT REMOVE THIS LOG
        // Must be the last instruction.
        logger.info("New CityMap with {} rows and {} columns", rows, cols);
    }

    /// Add the `station` to the intersection `isec`
    public void addChargingStation(Intersection isec, ChargingStation station) {
        // TODO: your code here
    }

    /// Returns the total number of rows in the city grid.
    public int getRows() { return rows; }

    /// Returns the total number of cols in the city grid.
    public int getCols() { return cols; }

    /// Returns the intersection located at row `r` and column `c`.
    public Intersection getIntersection(int r, int c) {
        if (r >= 0 && c >= 0 && r < rows && c < cols)
            return grid.get(c + rows*r);
        return null;
    }

    /// Returns the intersection object by `id`.
    public Intersection getIntersection(int id) {
        if (id >= 0 &&  id < rows*cols)
            return grid.get(id);
        return null;
    }

    /// Returns the intersection object located at coordinate `coord`.
    public Intersection getIntersection(Coordinate coord) {
        int idx = coord.x() + coord.y() * rows;
        if (idx >= 0 &&  idx < rows*cols)
            return grid.get(idx);
        return null;
    }

    /// Returns the coordinates of an intersection.
    public Coordinate getCoordinate(Intersection isec) {
        return new Coordinate(isec.id % rows, isec.id / rows);
    }

    /// Returns the nearest intersection to the `current` intersection.
    public Intersection findNearestChargerIntersection(Intersection current) {
        // TODO: your code here
        return null;
    }
}
