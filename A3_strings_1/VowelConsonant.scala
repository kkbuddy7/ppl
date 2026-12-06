import scala.io.StdIn
object VowelConsonant {
  def main(args: Array[String]): Unit = {
    print("Enter a string: ")
    val str = StdIn.readLine().toLowerCase()

    var vowels = 0
    var consonants = 0

    for (ch <- str) {
      if ("aeiou".contains(ch))
        vowels = vowels + 1
      else if (ch >= 'a' && ch <= 'z')
        consonants = consonants + 1
    }

    println("Vowels = " + vowels)
    println("Consonants = " + consonants)
  }
}
