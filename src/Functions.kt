fun main(args: Array<String>) {
    displayMessage("Rekayasa Perangkat Lunak", 10)
    println()

    val listNumber = listOf(1, 2, 3, 4, 5, 6)
    println("Jumlah nilai pada elemen listNumber = ${getSum(listNumber)}")
    println()

    var (x, y) = bigSmall(5, 3)
    println("Nilai x = $x")
    println("Nilai y = $y") // Diperbaiki typo dari PDF
    println()

    println("Max value from max function = ${max(4, 7)}")
    println("Max value from newMax function = ${newMax(3, 5)}")
    println()

    connectToDb()
    println()
    connectToDb("sqlserver", "depandi")
}

fun displayMessage(msg: String, count: Int) {
    var counter = 1
    while (counter <= count) {
        println("$msg $counter")
        counter++
    }
}

fun getSum(values: List<Int>): Int {
    var total = 0
    for (i in values) total += i
    return total
}

fun bigSmall(a: Int, b: Int): Pair<Int, Int> = if (a > b) Pair(a, b) else Pair(b, a)

fun max(a: Int, b: Int): Int = if (a > b) a else b

fun newMax(a: Int, b: Int): Int = if (a > b) a else b

fun connectToDb(hostname: String = "localhost", username: String = "mysql", password: String = "secret") {
    println("hostname: $hostname")
    println("username: $username")
    println("password: $password")
}