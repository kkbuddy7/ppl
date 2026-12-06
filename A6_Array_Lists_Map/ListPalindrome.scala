import scala.io.StdIn

object ListPalindrome {
  def main(args: Array[String]): Unit = {

    print("Enter number of elements: ")
    val n = StdIn.readInt()

    var list = List[Int]()

    for (i <- 1 to n) {
      print("Enter element: ")
      list = list :+ StdIn.readInt()
    }

    if (list == list.reverse)
      println("Palindrome")
    else
      println("Not Palindrome")
  }
}
