fun main(args: Array<String>) {
    val i: Int = 2
    for (j in 1..4) print(j)
    println()
    if (i in 1..10) {
        println("we found your number--$i")
    }
}