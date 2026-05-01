fun main(args: Array<String>) {
    if (15 > 5) println("True")
    println("The program continues here...")

    val a: Int = 5
    val b: Int = 2
    val max = if (a > b) a else b
    println("Maximum of a or b is $max")

    var myVar: Int = 0
    if (myVar == 0) myVar = 1
    else if (myVar == 1) myVar = 0
    else myVar = -1
    println("Nilai myVar adalah $myVar")

    print("\nEnter a number: ")
    val intNumber = readlnOrNull()?.toIntOrNull()
    if (intNumber != null && intNumber > 5) println("The number you entered is greater than 5!")
    println("Thanks for the input!")
}