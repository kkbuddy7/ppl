import scala.io.StdIn
object MaxMin {
  def main(args: Array[String]): Unit = {
    print("Enter number of elements: ")
    val n = StdIn.readInt()
    val arr = new Array[Int](n)
    for (i <- 0 until n) {
      print("Enter element: ")
      arr(i) = StdIn.readInt()
    }
    var max = arr(0)
    var min = arr(0)
    for (i <- 1 until n) {
      if (arr(i) > max)
        max = arr(i)
      if (arr(i) < min)
        min = arr(i)
    }
    println("Maximum = " + max)
    println("Minimum = " + min)
  }
}
