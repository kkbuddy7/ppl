import scala.io.StdIn
object Fibonacci {
  def fibonacci(n: Int): Unit = {
    var a = 0
    var b = 1
    for (i <- 1 to n) {
      print(a + " ")
      val next = a + b
      a = b
      b = next
    }
  }
  def main(args: Array[String]): Unit = {
    print("Enter number of terms: ")
    val n = StdIn.readInt()
    fibonacci(n)
  }
}
