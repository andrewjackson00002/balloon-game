package preparation

import scala.io.StdIn.readLine

@main
def runPreparationOO: Unit =
  val balloonInputs = BalloonInputParser.parse(readLine()) match

  case Some(balloonInputs) =>
    runCommandLoop(Game(balloonInputs))

  case None => println("Invalid balloon configuration")

def runCommandLoop(game: Game): Unit =
  
  while !game.isComplete do
    CommandInputParser.parse(readLine()) match
      case Some(Command.Inflate) =>
        val result = game.inflate
        if result == InflationResult.Burst then
            println("BURST")

      case Some(Command.Bank) =>
        game.bank

      case None => ()
  
  println(s"SCORE: ${game.score}")
  