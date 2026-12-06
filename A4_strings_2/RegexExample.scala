import scala.util.matching.Regex
object RegexExample {
  def main(args: Array[String]): Unit = {
    val pattern = "[0-9]+".r
    val input = "Order ID is 45892 and item code is 12."
    val matchResult = pattern.findFirstIn(input).getOrElse("No numbers found")
    println(s"First sequence of digits found: $matchResult")
    val allMatches = pattern.findAllIn(input)
    println("All numbers found:")
    allMatches.foreach(println)
  }
}