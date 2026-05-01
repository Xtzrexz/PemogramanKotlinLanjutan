fun main(args: Array<String>) {
    var cinema = arrayOf<Array<Int>>()
    for (i in 0..4) {
        var row = arrayOf<Int>()
        for (j in 0..4) row += 0
        cinema += row
    }
    for (row in cinema) {
        for (value in row) print("$value ")
        println()
    }

    cinema[2][2] = 1
    for (i in 1..3) cinema[3][i] = 1
    for (i in 0..4) cinema[4][i] = 1

    println()
    for (row in cinema) {
        for (value in row) print("$value ")
        println()
    }
}