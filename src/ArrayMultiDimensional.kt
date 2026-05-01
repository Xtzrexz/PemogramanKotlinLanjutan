fun main(args: Array<String>) {
    var cinemas = arrayOf<Array<Array<Int>>>()
    for (i in 0..2) {
        var cinema = arrayOf<Array<Int>>()
        for (j in 0..4) {
            var row = arrayOf<Int>()
            for (k in 0..4) row += 0
            cinema += row
        }
        cinemas += cinema
    }
    cinemas[1][2][3] = 1

    var floor = 1
    for (cinema in cinemas) {
        println("Floor: $floor")
        floor++
        for (row in cinema) {
            for (value in row) print("$value ")
            println()
        }
        println("-----------------")
    }
}