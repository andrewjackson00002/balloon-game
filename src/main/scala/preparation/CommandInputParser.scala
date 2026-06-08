package preparation

enum Command:
  case Inflate
  case Bank

object CommandInputParser:
  def parse(input: String): Option[Command] = 
    input.trim.toUpperCase match
      case "INFLATE" => Some(Command.Inflate)
      case "BANK" => Some(Command.Bank)
      case _ => None
  