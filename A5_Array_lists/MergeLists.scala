import scala.io.StdIn

object MergeLists {
  def main(args: Array[String]): Unit = {
    print("Enter number of elements in List 1: ")
    val n1 = StdIn.readInt()
    var list1 = List[Int]()
    for (i <- 1 to n1) {
      print("Enter element: ")
      list1 = list1 :+ StdIn.readInt()
    }
    print("Enter number of elements in List 2: ")
    val n2 = StdIn.readInt()
    var list2 = List[Int]()
    for (i <- 1 to n2) {
      print("Enter element: ")
      list2 = list2 :+ StdIn.readInt()
    }
    print("Enter new element: ")
    val x = StdIn.readInt() 
    println("Final List = " + ((list1.toSet union list2.toSet) + x).toList)
  }
}
