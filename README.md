# Java Traffic Simulation

A multithreaded Java Swing desktop application that models vehicle movement, traffic light transitions, and a live clock.

## Features
- Starts with three vehicles and three intersections.
- Independent worker threads for cars, traffic lights, and the clock.
- Start, pause, continue, and stop controls.
- Controls for adding cars and intersections.
- Visual traffic light states and vehicle position updates.

## Technologies and concepts
Java, Swing, AWT, object-oriented programming, ArrayList, Runnable, threads, enums, synchronization, volatile variables, and event-driven programming.

## Architecture
| Class | Responsibility |
| --- | --- |
| MainGUI | Application window and event listeners |
| SimulationManager | Object collections and simulation lifecycle |
| TrafficLight | Traffic signal state and timing |
| Car | Vehicle movement and response to traffic signals |
| TimeDisplay | Live system clock |

## Build and run
Install JDK 21 and open a terminal in the repository directory. A graphical desktop is required.

```sh
mkdir out
javac -d out *.java
java -cp out MainGUI
```

## Using the application
Click Start to launch the worker threads. Use Pause and Continue to control the simulation, or Stop to terminate the workers and clear the display. Add intersections and cars before starting for the current implementation to launch their workers.

## Current limitations and future improvements
- Vehicles currently reference the first intersection rather than navigating a network.
- Vehicles stop at red but do not reduce speed at yellow.
- Objects added while running do not automatically receive worker threads.
- Improve restart behavior and add automated tests for simulation logic.

## Verification
All source files compile with JDK 21. Interactive GUI behavior has not been verified in this packaging environment.
