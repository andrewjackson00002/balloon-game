package preparation

enum InflationResult:
  case Inflated
  case Burst
  case Ignored

enum BankingResult:
  case Banked
  case Ignored

case class CommandResult[T] (
  result: T,
  state: GameState
)

object Game:

  def initialise (balloons: List[Balloon]): GameState =
    GameState.initialise(balloons)

  def inflate (currentState: GameState): CommandResult[InflationResult] = 
    if currentState.isComplete then
      CommandResult(
        result =InflationResult.Ignored,
        state = currentState
      )
    else 
      val inflationCount = currentState.inflationCount + 1

      if inflationCount > currentState.currentBalloon.maxInflations then
        CommandResult(
          result = InflationResult.Burst,
          state = currentState.burst
        )
      else
        CommandResult(
          result = InflationResult.Inflated,
          state = currentState.inflate
        )

  def bank(currentState: GameState): CommandResult[BankingResult] = 
    if currentState.isComplete then
      CommandResult(
        result = BankingResult.Ignored,
        state = currentState
      )
    else
      CommandResult(
        result = BankingResult.Banked,
        state = currentState.bank
      )
