import scala.io.StdIn

object ReverseWords {
  def main(args: Array[String]): Unit = {
    print("Enter a string: ")
    val str = StdIn.readLine()

    val words = str.split(" ")

    for (word <- words) {
      print(word.reverse + " ")
    }
  }
}
