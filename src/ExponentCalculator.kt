fun main(args: Array<String>) {
    println("Exponent calculator\n===================")
    print("Enter the base: ")
    val a = readln().toInt()
    print("Enter the exponent: ")
    val n = readln().toInt()
    var result = a
    for (i in 1 until n) result *= a
    println("Result: $result")
    println("Thank you for using our exponent calculator")
}