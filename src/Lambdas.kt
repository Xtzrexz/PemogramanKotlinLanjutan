fun main(args: Array<String>) {
    println(MyFunction("Rekayasa Perangkat Lunak"))

    // Lambda Function
    val mylambda: (String) -> Unit = { s: String -> print(s) }
    val v: String = "Jurusan Teknik Informatika"
    mylambda(v)
    println()

    // Inline Function / Passing Lambda
    myFun(v, mylambda)
}

fun MyFunction(x: String): String = "Hey!! Welcome To---$x"

fun myFun(a: String, action: (String) -> Unit) {
    print("\nHeyyy!!!")
    action(a)
}