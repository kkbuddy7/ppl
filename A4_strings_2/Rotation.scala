import scala.io.StdIn

object Rotation {
  def main(args: Array[String]): Unit = {
    print("Enter first string: ")
    val str1 = StdIn.readLine()

    print("Enter second string: ")
    val str2 = StdIn.readLine()

    if (str1.length == str2.length && (str1 + str1).contains(str2))
      println("Strings are rotations")
    else
      println("Strings are not rotations")
  }
}
