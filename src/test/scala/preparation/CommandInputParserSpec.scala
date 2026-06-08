package preparation

import org.scalatest.funsuite.AnyFunSuite
import org.scalatest.matchers.should.Matchers

class CommandInputParserSpec extends AnyFunSuite with Matchers:

  test("parses the Inflate command when entered in lowercase"):
    CommandInputParser.parse("inflate") shouldBe Some(Command.Inflate)

  test("parses the Inflate command when entered in uppercase"):
    CommandInputParser.parse("INFLATE") shouldBe Some(Command.Inflate)

  test("parses the Inflate command when entered in mixed case"):
    CommandInputParser.parse("Inflate") shouldBe Some(Command.Inflate)

  test("parses the Inflate command when entered in has trailing spaces"):
    CommandInputParser.parse("Inflate ") shouldBe Some(Command.Inflate)

  test("parses the BANK command"):
    CommandInputParser.parse("Bank") shouldBe Some(Command.Bank)

  test("ignores any other command"):
    CommandInputParser.parse("foo") shouldBe None


