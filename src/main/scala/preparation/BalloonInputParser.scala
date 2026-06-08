package preparation

import scala.util.Try

object BalloonInputParser:
  def parse(input: String): Option[List[Balloon]] = 
    Try(
      input
      .trim
      .split("[,\\s]+")
      .toList
      .map(_.toInt)
      .map(x => Balloon(x))
    ).toOption