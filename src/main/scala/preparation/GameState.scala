package preparation

case class GameState private (
  balloons: List[Balloon],
  inflationCount: Int,
  score: Int,
  private val currentBalloonIndex: Int = 0

):
  def isComplete: Boolean = currentBalloonIndex >= balloons.length

  def currentBalloon: Balloon = balloons(currentBalloonIndex)

  def burst: GameState = 
    copy(
      inflationCount = 0,
      currentBalloonIndex = currentBalloonIndex + 1
    )

  def inflate: GameState = 
    copy(
      inflationCount = inflationCount + 1
    )

  def bank: GameState = 
    copy(
      inflationCount = 0,
      currentBalloonIndex = currentBalloonIndex + 1,
      score = score + inflationCount
    )

object GameState:

  def initialise(balloons: List[Balloon]): GameState = 
    GameState(
      balloons = balloons,
      currentBalloonIndex = 0,
      inflationCount = 0,
      score = 0
    )
