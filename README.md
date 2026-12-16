# Petri Lab — Microbe Simulation

## 1. Overview
This project is a Java OOP simulation of microbes in a Petri dish. The `Microbe` class stores each organism's name, species, energy, size, generation, and alive status, and handles feeding, metabolism, division, and death. The `PetriDish` class keeps all microbes in a fixed-size `Microbe[]` array (without `ArrayList`), runs simulation ticks, feeds the colony, removes dead microbes while keeping the order, and prints reports.

## 2. Build and Run
Compile from the project root folder:

    javac -d out src/*.java

Run the main simulation:

    java -cp out Main

Run the tests:

    java -cp out PetriTests

## 3. UML Diagram & Screenshots

### UML Class Diagram
![UML Class Diagram](docs/classes.png)

### Test Suite Output (`PetriTests`)
![PetriTests Output](docs/screenshots/PetriTests_results.png)

### Simulation Output (`Main`)
![Main Simulation Output](docs/screenshots/Main_results.png)

## 4. Reflection Questions

### Why do `species`, `energy`, and `generation` have no setters?
- `species`: a microbe's species is set when it is created and should not change later.
- `energy`: energy should only change through simulation actions like `eat()`, `metabolism()`, and `divide()`, so a direct setter could break the rules (such as `0..100` bounds or death checks).
- `generation`: generation shows lineage (`1` for initial microbes, `parent.generation + 1` for divided ones) and should not be edited manually.

### Why does `tick()` capture `int before = count` before the loop?
When a microbe divides during a tick, the new daughter microbe is added to the end of `slots` and `count` increases. Saving `before = count` before the loop ensures we only process the microbes that were already in the dish at the start of the tick, so newborn microbes do not act in the exact same tick they were created.

### Bug encountered and how it was fixed
- **Bug**: At first, running `Main` for 9 ticks with extra feeding kept every microbe alive, so no deaths appeared in the output.
- **Fix**: I increased the simulation to 18 ticks and fed the dish only on ticks 1 and 2 so some microbes would run out of energy, die, and get cleaned up by `removeDead()`.

## 5. AI Usage & Prompts
- **Tool**: Google Gemini.
- **Prompts / Usage**: Used for reviewing assignment requirements, checking edge-case conditions and the `before = count` loop logic in `tick()`, verifying test cases, and organizing the README structure.
