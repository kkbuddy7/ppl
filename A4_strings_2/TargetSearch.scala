import scala.io.StdIn

object TargetSearch {
  def main(args: Array[String]): Unit = {
    val arr = Array("Scala", "Java", "Python", "Scala Programming", "C++")

    print("Enter target string: ")
    val target = StdIn.readLine()

    for (str <- arr) {
      if (str.contains(target))
        println(str)
    }
  }
}
