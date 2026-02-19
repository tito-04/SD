package deti.sd.mt.ct;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import picocli.CommandLine;
import picocli.CommandLine.Option;
import picocli.CommandLine.Command;

import deti.sd.mt.ct.core.CityMap;

@Command(name = "mt-ct", mixinStandardHelpOptions = true, version = "25'26")
public class Simulation implements Runnable {

    @Option(names = {"-t", "--time"}, description = "Time unit (ms)")
    private int timeUnit = 1;

    @Option(names = {"-r", "--rows"}, description = "City Map rows")
    private int rows = 5;

    @Option(names = {"-c", "--cols"}, description = "City Map columns")
    private int cols = 5;

    @Option(names = {"-s", "--steps"}, description = "Number of simulation steps")
    private int steps = 10;

    @Option(names = {"-v", "--vehicle"}, description = "Number of vehicles")
    private int nvehicles= 5;

    @Option(names = {"-g", "--gui"}, description = "Run with a GUI")
    private boolean showGui;

    @Override
    public void run() {

        // 1. Initialize the Grid Map
        CityMap map = new CityMap(rows, cols);

        // 2. Spwan the Charging Stations
        // your code here

        // 3. Launch the vehicles
        // your code here

        // 4. Show GUI, if requested
        // your code here

        // 5. Wait for the vehicles threads to terminate
        // your code here
    }

    public static void main(String[] args) {
        int exitCode = new CommandLine(new Simulation()).execute(args);
        System.exit(exitCode);
    }
}
