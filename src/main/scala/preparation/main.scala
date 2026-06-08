package preparation


import scala.io.StdIn.readLine

@main
def runPreparation: Unit =
  val balloonInputs = BalloonInputParser.parse(readLine()) match

  case Some(balloonInputs) =>
    val initialState = Game.initialise(balloonInputs)

    runCommandLoop(initialState)

  case None => println("Invalid balloon configuration")

def runCommandLoop(initialState: GameState): Unit =
  
  var state: GameState = initialState

  while !state.isComplete do
    CommandInputParser.parse(readLine()) match
      case Some(Command.Inflate) =>
        val command = Game.inflate(state)
        state = command.state
        if command.result == InflationResult.Burst then
            println("BURST")

      case Some(Command.Bank) =>
        val command = Game.bank(state)
        state = command.state

      case None => ()
  
  println(s"SCORE: ${state.score}")
