import scala.io.StdIn
object ListDemo {
  def main(args: Array[String]): Unit = {
    print("Enter number of elements: ")
    val n = StdIn.readInt()
    var list = List[Int]()
    for (i <- 1 to n) {
      print("Enter element: ")
      list = list :+ StdIn.readInt()
    }
    println("Enter 3 elements to add:")
    for (i <- 1 to 3) {
      print("Enter element: ")
      list = list :+ StdIn.readInt()
      }
    list = list.filter(_ % 2 != 0)
    println("Final List = " + list)
    }}
