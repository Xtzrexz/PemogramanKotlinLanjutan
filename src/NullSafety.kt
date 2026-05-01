fun main(args: Array<String>) {
    // Nullable types
    var maybeNumber: Int? = 15
    maybeNumber = null
    println("maybeNumber: $maybeNumber ${maybeNumber?.hashCode()}")

    // The !! operator
    maybeNumber = 15
    println(maybeNumber!! * 2)
    // maybeNumber = null
    // println(maybeNumber!! * 2) // Akan throw NullPointerException

    // Null Check
    if (maybeNumber != null) println(maybeNumber * 2)
    else println("The entered value isn't a number")

    // Safe Calls
    maybeNumber?.let { println(it) }

    // Elvis Operator
    var maybeWelcome: String? = "Hello world"
    println(maybeWelcome?.length ?: 0)
}