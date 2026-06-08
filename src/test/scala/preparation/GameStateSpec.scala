package preparation

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class GameStateSpec extends AnyFunSuite with Matchers:

  test("initialising should have a inflation count of zero"):
    val balloonA = Balloon(2)
    
    val state = GameState.initialise(List(balloonA))

    state.inflationCount shouldBe 0

  test("initialising should have a score of zero"):
    val balloonA = Balloon(2)

    val state = GameState.initialise(List(balloonA))

    state.score shouldBe 0

  test("initialising should have the first balloon in the list as the current one"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)

    val state = GameState.initialise(List(balloonA, balloonB))

    state.currentBalloon shouldBe balloonA

  test("bursting a balloon should advance to next balloon"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)

    val initialState = GameState.initialise(List(balloonA, balloonB))    
    val burstState = initialState.burst

    burstState.currentBalloon shouldBe balloonB

  test("bursting a balloon should reset the inflation count to zero"):
    val balloonA = Balloon(2)

    val initialState = GameState.initialise(List(balloonA))    
    val burstState = initialState.burst

    burstState.inflationCount shouldBe 0

  test("inflating a balloon should increase the inflation count"):
    val balloonA = Balloon(2)

    val initialState = GameState.initialise(List(balloonA))
    val inflateStateA = initialState.inflate
    val inflateStateB = inflateStateA.inflate

    inflateStateB.inflationCount shouldBe 2

  test("banking should reset the inflation count to zero"):
    val balloonA = Balloon(2)

    val initialState = GameState.initialise(List(balloonA))
    val inflateState = initialState.inflate
    val bankingState = inflateState.bank

    bankingState.inflationCount shouldBe 0

  test("banking should advance to next balloon"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)

    val initialState = GameState.initialise(List(balloonA, balloonB))    
    val bankState = initialState.bank

    bankState.currentBalloon shouldBe balloonB

  test("banking should increase the score by the inflation count"):
    val balloonA = Balloon(3)

    val initialState = GameState.initialise(List(balloonA))    
    val inflateStateA = initialState.inflate
    val inflateStateB = inflateStateA.inflate
    val bankState = inflateStateB.bank

    bankState.score shouldBe 2

  test("if there are more balloons to be handled then the game should not be complete"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)

    val initialState = GameState.initialise(List(balloonA, balloonB))
    val burstState = initialState.burst

    burstState.isComplete shouldBe false

  test("if there are no more balloons to be handled then the game should complete"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)

    val initialState = GameState.initialise(List(balloonA, balloonB))
    val burstStateA = initialState.burst
    val burstStateB = burstStateA.burst

    burstStateB.isComplete shouldBe true    