# Balloon Game

## Overview

This solution implements a Balloon Game kata run from the console, written in Scala 3

The first input is a space (or comma) separated list of integers. Each integer represents a balloon and the maximum number of times it can be inflated before bursting.

The application will then allow the user to enter either
  - `INFLATE`: This will inflate the current balloon
  - `BANK`. This will bank a score and move onto the next balloon.

_Note_: Commands are case insensitive.

A score is given for every time a balloon is successfully inflated. Banking will store that score and move onto the next balloon in the list. If a balloon bursts then no score is given for that balloon, a message of BURST will be shown, and the game moves onto the next balloon.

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
 - SBT
 - Scala 3

## Domain Design

- `Balloon` represents a balloon. It is an immutable value object only containing the maximum number of inflations it allows.

- `GameState` represents the state of a game at a point in time. The responsibilities of this code are to
  - Keep the current score
  - Determine if all balloons have been played.
  - Produce the next game state after inflation, banking, or bursting.
- `Game` represents the game rules and is responsible for
  - The result of any commands issued to the game.
  - Returning the new state of a game after a command invocation
- `InflationResult` describes the outcome of an inflate action as a domain
  concept:
    - `Inflated`: The balloon was successfully inflated
    - `Burst`: The balloon was inflated past its limit and has burst
    - `Ignored`: This occurs when inflation is attempted after the last balloon has been played
- `BankingResult` describes the outcome of a bank action:
  - `Banked`: The current score was successfully banked
  - `Ignored`: Banking was attempted after all balloons had been played    
- `Command` describes the user actions the game understands:
  - `Inflate`
  - `Bank`
- `BalloonInputParser` and `CommandInputParser` keep input parsing separate
  from game rules.
- `main.scala` wires the parsers and `Game` together for the command-line
  interface.

## Approach

An earlier object-oriented implementation is available on the [`oo-version`](https://github.com/andrewjackson00002/balloon-game/tree/oo-version) branch.
This version refactors the same behaviour towards immutable state and deterministic state transitions.

## Tests
In addition to unit tests, an acceptance test suite was added which executes the application through stdin/stdout. This provides confidence that the application wiring, parsing and game logic work correctly when exercised as a user would interact with the system. 

This is run via the test suite using `sbt test`
