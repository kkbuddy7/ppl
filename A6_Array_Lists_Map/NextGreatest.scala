import scala.io.StdIn

object NextGreatest {
  def main(args: Array[String]): Unit = {

    print("Enter number of elements: ")
    val n = StdIn.readInt()

    val arr = new Array[Int](n)

    for (i <- 0 until n) {
      print("Enter element: ")
      arr(i) = StdIn.readInt()
    }

    for (i <- 0 until n - 1) {
      var max = arr(i + 1)

      for (j <- i + 1 until n) {
        if (arr(j) > max)
          max = arr(j)
      }

      arr(i) = max
    }

    if (n > 0)
      arr(n - 1) = -1

    println("Modified array = " + arr.mkString(", "))
  }
}
