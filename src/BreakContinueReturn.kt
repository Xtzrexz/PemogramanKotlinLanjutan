fun main(args: Array<String>) {
    println("Example of Break and Continue in For-Loop")
    for (x in 1..10) {
        if (x == 7) break
        if (x == 3) continue
        print("$x ")
    }
    println()

    println("\nExample of return in For-Loop")
    returnLoop()
}

fun returnLoop() {
    for (x in 1..10) {
        if (x < 5) print("${x - 1} ")
        else return
        print("$x ")
    }
    println("Tidak akan pernah dieksekusi")
}