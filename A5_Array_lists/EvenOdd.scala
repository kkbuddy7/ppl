import scala.io.StdIn

object EvenOdd {
  def main(args: Array[String]): Unit = {
    print("Enter number of elements: ")
    val n = StdIn.readInt()
    val arr = new Array[Int](n)
    for (i <- 0 until n) {
      print("Enter element: ")
      arr(i) = StdIn.readInt()
    }
    var even = List[Int]()
    var odd = List[Int]()
    for (n <- arr) {
      if (n % 2 == 0)
        even = even :+ n
      else
        odd = odd :+ n
    }
    println("Even List = " + even)
    println("Odd List = " + odd)
  }
}
