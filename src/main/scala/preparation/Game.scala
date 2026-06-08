package preparation

enum InflationResult:
  case Inflated
  case Burst
  case Ignored

class Game (balloons: List[Balloon]):
  private var currentBalloonIndex: Int = 0
  private var currentScore: Int = 0
  private var inflations: Int = 0

  def inflate: InflationResult =
    if isComplete then
      InflationResult.Ignored
    else
      val currentBalloon = balloons(currentBalloonIndex)

      if currentBalloon.inflate() then
        inflations += 1
        InflationResult.Inflated
      else
        currentBalloonIndex += 1
        inflations = 0
        InflationResult.Burst
      
  def bank: Unit =
    currentScore = currentScore + inflations
    inflations = 0
    currentBalloonIndex += 1

  def score = currentScore

  def isComplete = currentBalloonIndex >= balloons.length