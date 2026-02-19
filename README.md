# MT-City Traffic - Multithreaded City Simulation

This project is a multithreaded traffic simulation template developed for the **Sistemas Distribuídos (SD)** course at the **University of Aveiro (UAveiro)**, academic year 2025/2026.

## Overview

The simulation models a city grid where multiple autonomous vehicles navigate between intersections and charging stations. It is designed to demonstrate multithreading, synchronization, and distributed system concepts in a Java environment.

## Getting Started

### Building the Project

You can use the provided `makefile` to build and manage the project:

```bash
# Compile the source code
make compile

# Clean build artifacts
make clean
```

### Running the Simulation

Use the `run` script or the `make run` command. The simulation supports several command-line arguments thanks to [picocli](https://picocli.info/).

```bash
# Basic run with default parameters
make run

# Run with custom parameters
./run --rows 10 --cols 10 --vehicle 20 --steps 100 --time 50
```

**Note**: The `run` script compiles the project before executing.

#### Command-Line Options

| Option | Shorthand | Description | Default |
| :--- | :--- | :--- | :--- |
| `--time` | `-t` | Time unit duration in milliseconds | 1 |
| `--rows` | `-r` | Number of rows in the City Map | 5 |
| `--cols` | `-c` | Number of columns in the City Map | 5 |
| `--steps` | `-s` | Total number of simulation steps | 10 |
| `--vehicle` | `-v` | Number of vehicles to spawn | 5 |
| `--gui` | `-g` | Flag to enable the Graphical User Interface | false |

## Project Structure

- `src/main/java/deti/sd/mt/ct/Simulation.java`: Main entry point and orchestration.
- `src/main/java/deti/sd/mt/ct/core/`:
  - `CityMap.java`: Grid representation of the city.
  - `Intersection.java`: Logic for handling traffic at intersections.
  - `Vehicle.java`: Autonomous vehicle logic (Thread-based).
  - `ChargingStation.java`: Infrastructure for vehicle recharging.
- `src/main/java/deti/sd/mt/ct/model/`: Common data types like `Coordinate`, `Direction`, and `MoveType`.
- `src/main/java/deti/sd/mt/ct/ui/`: Components for the simulation GUI.

## Features to Implement

As this is a template, several core functionalities need to be implemented:
1. **Charging Station Spawning**: Logic to place stations on the map.
2. **Vehicle Lifecycle**: Launching vehicle threads and managing their movement.
3. **Synchronization**: Ensuring thread-safe interactions between vehicles and shared resources (Intersections/Stations).
4. **GUI Integration**: Visualizing the simulation state in real-time.
