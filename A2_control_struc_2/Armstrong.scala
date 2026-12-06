import scala.io.StdIn
object Armstrong {
  def isArmstrong(n: Int): Boolean = {
    var temp = n
    var power = 0
    var sum = 0
    var x = n
    while (x > 0) {
      power = power + 1
      x = x / 10
    }
    temp = n
    while (temp > 0) {
      val digit = temp % 10
      sum = sum + math.pow(digit, power).toInt
      temp = temp / 10
    }
    sum == n
  }
  def main(args: Array[String]): Unit = {
    print("Enter a number: ")
    val n = StdIn.readInt()
    if (isArmstrong(n))
      println("Armstrong number")
    else
      println("Not an Armstrong number")
  }
}
