import scala.io.StdIn

object LastThreeSum {
  def main(args: Array[String]): Unit = {

    print("Enter number of elements: ")
    val n = StdIn.readInt()

    val arr = new Array[Int](n)

    for (i <- 0 until n) {
      print("Enter element: ")
      arr(i) = StdIn.readInt()
    }

    if (arr.isEmpty)
      println("Sum = 0")
    else if (arr.length < 3)
      println("Sum = " + arr.sum)
    else
      println("Sum = " + arr.takeRight(3).sum)
  }
}
