package preparation

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class GameSpec extends AnyFunSuite with Matchers:

  test("Inflating a balloon within a limit should give an Inflated result"):
    val balloonA = Balloon(2)
    val initialState = Game.initialise(List(balloonA))
    val commandA = Game.inflate(initialState)

    commandA.result shouldBe InflationResult.Inflated

  test("Inflating a balloon past its limit give a Burst result"):
    val balloonA = Balloon(2)
    val initialState = Game.initialise(List(balloonA))
    val commandA = Game.inflate(initialState)
    val commandB = Game.inflate(commandA.state)
    val commandC = Game.inflate(commandB.state)

    commandC.result shouldBe InflationResult.Burst

  test("Inflating a balloon past its limit should move to the next balloon"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)
    
    val initialState = Game.initialise(List(balloonA, balloonB))

    val commandA = Game.inflate(initialState)
    val commandB = Game.inflate(commandA.state)
    val commandC = Game.inflate(commandB.state)
    val commandD = Game.inflate(commandC.state) // This should be on second balloon

    commandD.result shouldBe InflationResult.Inflated

  test("banking should increment the score"):
    val balloonA = Balloon(2)
    val initialState = Game.initialise(List(balloonA))
    val commandA = Game.inflate(initialState)
    val commandB = Game.inflate(commandA.state)
    val commandC = Game.bank(commandB.state)

    commandC.state.score shouldBe 2

  test("banking should reset the inflation count"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)

    val initialState = Game.initialise(List(balloonA, balloonB))

    val commandA = Game.inflate(initialState)
    val commandB = Game.inflate(commandA.state)
    val commandC = Game.bank(commandB.state)
    val commandD = Game.inflate(commandC.state) // This should now be on second balloon
    val commandE = Game.bank(commandD.state)
    
    commandE.state.score shouldBe 3

  test("banking should move onto the next balloon"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)

    val initialState = Game.initialise(List(balloonA, balloonB))

    val commandA = Game.inflate(initialState)
    val commandB = Game.inflate(commandA.state)
    val commandC = Game.bank(commandB.state)
    val commandD = Game.inflate(commandC.state) // This should now be on second balloon

    commandD.result shouldBe InflationResult.Inflated

  test("inflating past the balloon limit give an ignore result"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)

    val initialState = Game.initialise(List(balloonA, balloonB))

    val commandA = Game.inflate(initialState)
    val commandB = Game.inflate(commandA.state)
    val commandC = Game.inflate(commandB.state) // Burst here and move to next balloon

    val commandD = Game.inflate(commandC.state)
    val commandE = Game.bank(commandD.state)

    val commandF = Game.inflate(commandE.state)

    commandF.result shouldBe InflationResult.Ignored

  test("banking past the balloon limit give an ignore result"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)

    val initialState = Game.initialise(List(balloonA, balloonB))

    val commandA = Game.inflate(initialState)
    val commandB = Game.inflate(commandA.state)
    val commandC = Game.bank(commandB.state) // Burst here and move to next balloon

    val commandD = Game.inflate(commandC.state)
    val commandE = Game.bank(commandD.state)

    val commandF = Game.bank(commandE.state)

    commandF.result shouldBe BankingResult.Ignored
