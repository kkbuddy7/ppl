import scala.io.StdIn

object ArraySearch {
  def main(args: Array[String]): Unit = {
    print("Enter number of elements: ")
    val n = StdIn.readInt()
    val arr = new Array[Int](n)
    for (i <- 0 until n) {
      print("Enter element: ")
      arr(i) = StdIn.readInt()
    }
    print("Enter element to search: ")
    val x = StdIn.readInt()
    val index = arr.indexOf(x)
    if (index != -1)
      println("Element found at index " + index)
    else
      println("Element not found")
  }
}
