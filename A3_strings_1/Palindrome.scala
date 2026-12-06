import scala.io.StdIn
object Palindrome {
  def main(args: Array[String]): Unit = {
    print("Enter a string: ")
    val str = StdIn.readLine()

    val result = if (str == str.reverse) "Palindrome" else "Not Palindrome"

    result match {
      case "Palindrome" => println("Palindrome")
      case _ => println("Not Palindrome")
    }
  }
}
