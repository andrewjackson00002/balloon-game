package preparation

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

import java.io.{ByteArrayInputStream, ByteArrayOutputStream, PrintStream}

class EndToEndSpec extends AnyFunSuite with Matchers:

  test("Single balloon test inflated twice then banked should score 2 points"):
    val input = 
      """2
      |inflate
      |inflate
      |bank
      |""".stripMargin

    val output = runApplication(input)

    output should include("SCORE: 2") 

  test("Single balloon inflated past limit should score 0 points"):
    val input = 
      """2
      |inflate
      |inflate
      |inflate
      |bank
      |""".stripMargin

    val output = runApplication(input)

    output should include("SCORE: 0") 

  test("Input of non integer inflation counts should give an error message"):
    val input = "foo bar baz"

    val output = runApplication(input)

    output should include("Invalid balloon configuration") 

  test("Bursting a balloon should print Burst"):
    val input = 
      """2
      |inflate
      |inflate
      |inflate
      |""".stripMargin

    val output = runApplication(input)

    output should include("BURST") 

  test("Multiple balloon list where all balloons are burst should score 0"):
    val input = 
      """2,1,3
      |inflate
      |inflate
      |inflate
      |inflate
      |inflate
      |inflate
      |inflate
      |inflate
      |inflate
      |""".stripMargin

    val output = runApplication(input)

    output should include("SCORE: 0") 

  test("Multiple balloon list where all balloons are inflated to maximum then banked should score maximum points"):
    val input = 
      """2,1,3
      |inflate
      |inflate
      |bank
      |inflate
      |bank
      |inflate
      |inflate
      |inflate
      |bank
      |""".stripMargin

    val output = runApplication(input)

    output should include("SCORE: 6")

  test("Multiple balloon list where mixture of bank and burst occur should give correct score"):
    val input = 
      """2,4,1
      |inflate
      |inflate
      |inflate
      |inflate
      |bank
      |inflate
      |bank
      |""".stripMargin

    val output = runApplication(input)

    output should include("SCORE: 2")

  test("Invalid commands should do nothing"):
    val input = 
      """2
      |inflate
      |inflate
      |float
      |bank
      |""".stripMargin

    val output = runApplication(input)

    output should include("SCORE: 2")     

  test("Banking without inflating should score 0"):
    val input = 
      """2
      |bank
      |""".stripMargin

    val output = runApplication(input)

    output should include("SCORE: 0") 


  private def runApplication(input: String): String =
    val in = new ByteArrayInputStream(input.getBytes)
    val out = new ByteArrayOutputStream()

    Console.withIn(in) {
      Console.withOut(new PrintStream(out)) {
        runPreparation
      }
    }

    out.toString