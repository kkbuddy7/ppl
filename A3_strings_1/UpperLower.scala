import scala.io.StdIn
object UpperLower {
  def main(args: Array[String]): Unit = {
    print("Enter a string: ")
    val str = StdIn.readLine()
    var count = 0
    for (ch <- str) {
      if (ch >= 'A' && ch <= 'Z')
        count = count + 1
    }
    println("Uppercase letters = " + count)
    println("Lowercase string = " + str.toLowerCase)
  }
}