package preparation

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class GameSpec extends AnyFunSuite with Matchers:

  test("Inflating a balloon within a limit should give an Inflated result"):
    val balloon = Balloon(2)
    val game = Game(List(balloon))

    val result = game.inflate

    result shouldBe InflationResult.Inflated

  test("Inflating a balloon past its limit give a Burst result"):
    val balloon = Balloon(2)
    val game = Game(List(balloon))

    game.inflate
    game.inflate
    val result = game.inflate

    result shouldBe InflationResult.Burst

  test("Inflating a balloon past its limit should move to the next balloon"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)
    
    val game = Game(List(balloonA, balloonB))

    game.inflate
    game.inflate
    game.inflate // burst here and move to next balloon

    val result = game.inflate

    result shouldBe InflationResult.Inflated

  test("banking should increment the score"):
    val balloon = Balloon(2)
    val game = Game(List(balloon))

    game.inflate
    game.inflate
    game.bank

    game.score shouldBe 2

  test("banking should reset the inflation count"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)
    
    val game = Game(List(balloonA, balloonB))

    game.inflate
    game.inflate
    game.bank 
    game.inflate
    game.bank

    game.score shouldBe 3

  test("banking should move onto the next balloon"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)
    
    val game = Game(List(balloonA, balloonB))

    game.inflate
    game.inflate
    game.bank 

    val result = game.inflate // this should be Inflated as now on 2nd balloon
    result shouldBe InflationResult.Inflated

  test("inflating past the balloon limit should not score any points"):
    val balloonA = Balloon(2)
    val balloonB = Balloon(4)
    
    val game = Game(List(balloonA, balloonB))

      // First balloon
    game.inflate
    game.inflate
    game.inflate // burst here and move to next balloon

    game.inflate
    game.bank

    game.score shouldBe 1    

  test("Inflating once all balloons have been played should return an Ignored result"):
    val balloon = Balloon(2)
    val game = Game(List(balloon))

    game.inflate
    game.inflate
    game.inflate
    val result = game.inflate

    result shouldBe InflationResult.Ignored


