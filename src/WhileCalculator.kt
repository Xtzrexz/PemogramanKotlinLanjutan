fun main(args: Array<String>) {
    println("Welcome to our calculator")
    var goOn = "yes"
    while (goOn == "yes") {
        print("Enter the first number: ")
        val a = readln().toDouble()
        print("Enter the second number: ")
        val b = readln().toDouble()
        println("Choose operation:\n1- addition\n2- subtraction\n3- multiplication\n4- division")
        val choice = readln().toInt()
        var result: Double = 0.0
        when (choice) {
            1 -> result = a + b
            2 -> result = a - b
            3 -> result = a * b
            4 -> result = a / b
        }
        if (choice in 1..4) println("Result: $result")
        else println("Invalid choice")
        print("Would you like to make another calculation? [yes/no]: ")
        goOn = readln()
    }
    println("Thank you for using our calculator.")
}