package preparation

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class BalloonInputParserSpec extends AnyFunSuite with Matchers:

  test("parses inflation limits separated by spaces"):
    val expectedResult = List(
      Balloon(1),
      Balloon(2),
      Balloon(3)
    )

    BalloonInputParser.parse("1 2 3") shouldBe Some(expectedResult)

  test("parses inflation limits separated by multiple spaces"):
    val expectedResult = List(
      Balloon(1),
      Balloon(2),
      Balloon(3)
    )
    BalloonInputParser.parse("1  2  3") shouldBe Some(expectedResult)

  test("parses inflation limits separated by commas and spaces"):
    val expectedResult = List(
      Balloon(1),
      Balloon(2),
      Balloon(3)
    )
    BalloonInputParser.parse("1, 2, 3") shouldBe Some(expectedResult)

  test("returns none for invalid balloon inflation limits"):
    BalloonInputParser.parse("foo, bar, baz") shouldBe None