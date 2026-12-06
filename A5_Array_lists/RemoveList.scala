import scala.io.StdIn

object RemoveList {
  def main(args: Array[String]): Unit = {
    print("Enter number of elements: ")
    val n = StdIn.readInt()
    var list = List[Int]()
    for (i <- 1 to n) {
      print("Enter element: ")
      list = list :+ StdIn.readInt()
    }
    println("Original List = " + list)
    print("Enter element to remove by value: ")
    val value = StdIn.readInt()
    val byValue = list.filterNot(_ == value)
    println("After removing by value = " + byValue)
    print("Enter index to remove: ")
    val index = StdIn.readInt()
    if (index >= 0 && index < list.length) {
      val byIndex = list.patch(index, Nil, 1)
      println("After removing by index = " + byIndex)
    } else {
      println("Invalid index")
    }
  }
}
