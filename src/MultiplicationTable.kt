fun main(args: Array<String>) {
    println("Simple multiplication table using loops:")
    for (multiplier in 1..10) {
        for (i in 1..10) print("${i * multiplier} ")
        println()
    }

    println("\n\nHere's a simple multiplication table using nested loops:")
    for (i in 1..10) {
        for (j in 1..10) print("${i * j}\t")
        println()
    }
}