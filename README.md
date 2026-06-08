# Balloon Game

## Overview

This solution implements a Balloon Game kata run from the console.

The first input is a space (or comma) separated list of integers. Each integer represents a balloon and the maximum number of times it can be inflated before bursting.

The application will then allow the user to enter either
  - `INFLATE`: This will inflate the current balloon
  - `BANK`. This will bank a score and move onto the next balloon.

_Note_: Commands are case insensitive.

A score is given for every time a balloon is successfully inflated. Banking will store that score and move onto the next balloon in the list. If a balloon bursts then no score is given for that balloon, a message of BURST will be shown, and the game move onto the next balloon.

The game ends when all the balloons have been played: either via a bank or a burst scenario.

## Running

The application can be run using

```bash
sbt run
```

The test suite can be run using

```bash
sbt test
```

## Dependencies
 - SBT: v1.12.11 onwards
 - Scala 3

## Domain Design

This application is structured around the objects in the problem domain rather than around a single procedural script.

- `Balloon` represents one playable balloon. It owns its maximum safe inflation count and tracks how many times it has been inflated.
- `Game` coordinates a list of balloons. It owns the current balloon position, the current unbanked inflations, and the total score. 
- `InflationResult` describes the outcome of an inflate action as a domain
  concept:
    - `Inflated`: The balloon was successfully inflated
    - `Burst`: The balloon was inflated past its limit and has burst
    - `Ignored`: This occurs when inflation is attempted after the last balloon has been played
- `Command` describes the user actions the game understands:
  - `Inflate`
  - `Bank`
- `BalloonInputParser` and `CommandInputParser` keep input parsing separate
  from game rules.
- `main.scala` wires the parsers and `Game` together for the command-line
  interface.

In this approach that the rules live close to the objects they affect. 
- A `Balloon` knows how to inflate itself, 
- `Game` knows how inflation, bursting, banking, scoring, and completion fit together. 
- Parsing and console interaction stay at the edges of the application.

## Alternative Version

A functional refactor of this solution is available on the `main` branch.

## Tests
In addition to unit tests, an acceptance test suite was added which executes the application through stdin/stdout. This provides confidence that the application wiring, parsing and game logic work correctly when exercised as a user would interact with the system. 

This is run via the test suite using `sbt test`
