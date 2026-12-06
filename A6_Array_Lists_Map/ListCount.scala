import scala.io.StdIn

object ListCount {
  def main(args: Array[String]): Unit = {

    print("Enter number of elements: ")
    val n = StdIn.readInt()

    var list = List[Int]()

    for (i <- 1 to n) {
      print("Enter element: ")
      list = list :+ StdIn.readInt()
    }

    for (x <- list.distinct) {
      println(x + " = " + list.count(_ == x))
    }
  }
}
