# Lemonade Stand Simulation

A Java-based lemonade stand simulation developed during a live coding demonstration to introduce an entry-level programming audience to more advanced object-oriented design concepts.

## Overview

The project simulates the operation of a lemonade stand over a configurable number of days. Customers arrive with randomly selected bills, and the stand must process their payments using the available change in its cash register.

If the stand cannot provide the required change, the remaining customers are left unserved. At the end of each day, excess money is removed from the register while retaining funds for subsequent days.

The simulation collects and analyzes daily results to evaluate the performance of the lemonade stand.

## Disclaimer

This project was developed during a short, time-constrained live coding session. As such, the code may contain inconsistencies, shortcuts and opportunities for refactoring. The primary focus was on demonstrating programming concepts in an accessible and interactive manner rather than producing a polished, optimized or production-ready implementation.

## Educational Purpose

The primary goal of this project was to demonstrate how fundamental programming concepts can be combined into a structured, maintainable object-oriented application.

Rather than focusing solely on solving the underlying simulation problem, the live coding session explored how responsibilities, state, behavior and data can be distributed across different components of a software system.

The project demonstrates:

- Object-oriented design and domain modeling
- Encapsulation and abstraction
- Separation of concerns
- Composition of objects
- Java records and immutable data structures
- Defensive copying and constructor validation
- Enums and collection-based data structures
- Weighted random selection
- Greedy algorithms for change-making
- Statistical aggregation and analysis

## Project Structure

The application is divided into three main packages, each with a distinct responsibility.

| Package | Responsibility |
|---|---|
| `Domain` | Models the lemonade stand, customers, bills and cash register. |
| `Simulation` | Handles customer generation, simulation execution, configuration and result collection. |
| `Statistics` | Analyzes simulation results and presents aggregated statistics. |

This separation keeps the business logic independent of the simulation process and its statistical evaluation.

## Simulation Features

- Configurable simulation duration
- Randomized daily customer counts
- Configurable probability distributions for bill denominations
- Transactional payment processing
- Automatic change calculation
- End-of-day register management
- Historical register snapshots
- Run-length encoded customer queue previews
- Daily and aggregated performance statistics

## Example Output

```text
SIMULATION SUMMARY
Days: 30 total | 30 successful | 0 failed | 100,00% success rate
Customers: 245 total | 245 handled | 0 failed | 100,00% success rate | 8,17 per day
Money: 1175 removed | 50 left | 1225 total
```

## Design Philosophy

The implementation emphasizes readability, explicit responsibilities and meaningful abstractions over premature optimization or unnecessary architectural complexity.

The lemonade stand serves as a simple, accessible problem domain through which more sophisticated software design principles can be introduced without requiring extensive prior programming experience.

## Limitations

As this project originated from a live coding demonstration, it is primarily an educational implementation rather than a production-ready application.

The simulation intentionally simplifies real-world business operations, and certain algorithms prioritize clarity and accessibility over mathematical optimality.

## Technologies
- Java
- Java Collections Framework
- Java Records
- Java Standard Library

No external dependencies are required.

## License
The original source code and educational material are licensed
under the Creative Commons Attribution 4.0 International License
(CC BY 4.0).
