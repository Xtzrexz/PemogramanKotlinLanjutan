fun main(args: Array<String>) {
    println("Welcome to our calculator")
    print("Enter the first number: ")
    val a = readln().toDouble()
    print("Enter the second number: ")
    val b = readln().toDouble()
    println("Choose one of the following operations:\n1- addition\n2- subtraction\n3- multiplication\n4- division")
    val choice = readln().toInt()
    var result = 0.0
    when (choice) {
        1 -> result = a + b
        2 -> result = a - b
        3 -> result = a * b
        4 -> result = a / b
    }
    if (choice in 1..4) println("Result: $result")
    else println("Invalid choice")
    println("Thank you for using our calculator.")
}