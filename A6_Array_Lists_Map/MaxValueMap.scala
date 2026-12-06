import scala.io.StdIn

object MaxValueMap {
  def main(args: Array[String]): Unit = {

    print("Enter number of elements: ")
    val n = StdIn.readInt()

    var map = Map[String, Int]()

    for (i <- 1 to n) {
      print("Enter key: ")
      val key = StdIn.readLine()
      print("Enter value: ")
      val value = StdIn.readInt()
      map = map + (key -> value)
    }

    val max = map.values.max

    println("Keys with maximum value = " + map.filter(_._2 == max).keys.toSet)
  }
}
