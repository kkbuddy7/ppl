import scala.io.StdIn
object EvenOddCheck {
  def main(args: Array[String]): Unit = {
    print("Enter an integer: ")
    val number = StdIn.readInt()
    val result = if (number % 2 == 0) "Even" else "Odd"
    println(s"The number $number is $result.")
 }
}