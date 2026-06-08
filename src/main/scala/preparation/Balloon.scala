package preparation

case class Balloon (maxInflations: Int):
  var inflationCount: Int = 0

  def inflate(): Boolean = 
    if inflationCount < maxInflations then
      inflationCount += 1
      true
    else
      false
