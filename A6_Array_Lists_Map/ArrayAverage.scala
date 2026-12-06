import scala.io.StdIn

object ArrayAverage {
  def main(args: Array[String]): Unit = {

    print("Enter number of elements: ")
    val n = StdIn.readInt()

    val arr = new Array[Int](n)

    for (i <- 0 until n) {
      print("Enter element: ")
      arr(i) = StdIn.readInt()
    }

    val average = arr.sum.toDouble / arr.length

    println("Average = " + average)
  }
}
