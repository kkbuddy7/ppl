object ListOperationsDemo {
  def main(args: Array[String]): Unit = {
    // Creating an initial list
    val numbers = List(20, 30, 40)
    println(s"Original List: $numbers")
    // 1. ADD ELEMENTS
    val prependedList = 10 :: numbers // Prepend element
    val appendedList = prependedList :+ 50 // Append element
    println(s"List after adding 10 (front) & 50 (end): $appendedList")
    // 2. REMOVE ELEMENTS
    val removedValue = appendedList.filterNot(_ == 30) // Remove by value (30)
    println(s"List after removing value 30: $removedValue")
    val removedByIndex = removedValue.patch(1, Nil, 1) // Remove element at index 1
    println(s"List after removing element at index 1: $removedByIndex")
  }
}