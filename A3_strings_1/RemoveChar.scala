import scala.io.StdIn
object RemoveChar {
  def main(args: Array[String]): Unit = {
    print("Enter a string: ")
    val str = StdIn.readLine()

    print("Enter position: ")
    val pos = StdIn.readInt()

    if (pos >= 0 && pos < str.length)
      println("New string = " + str.take(pos) + str.drop(pos + 1))
    else
      println("Invalid position")
  }
}
