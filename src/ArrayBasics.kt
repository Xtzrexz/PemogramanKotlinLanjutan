fun main(args: Array<String>) {
    var arrA = arrayOf<Int>()
    arrA += 34
    println(arrA[0])

    var arrB = arrayOf<Int>()
    for (i in 1..10) arrB += i
    for (i in arrB) print("$i ")
    println()

    // Array with lambda initializer
    val asc = Array(5) { i -> (i * i).toString() }
    asc.forEach { println(it) }
}