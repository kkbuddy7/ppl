import scala.io.StdIn

object ArraySum {
  def main(args: Array[String]): Unit = {

    print("Enter number of elements: ")
    val n = StdIn.readInt()

    val arr = new Array[Int](n)

    for (i <- 0 until n) {
      print("Enter element: ")
      arr(i) = StdIn.readInt()
    }

    println("Sum using sum() = " + arr.sum)

    var sum = 0
    for (x <- arr) {
      sum = sum + x
    }

    println("Sum using for loop = " + sum)
  }
}
