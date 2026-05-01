class Person(var name: String, var age: Int)

fun main(args: Array<String>) {
    // listOf
    val numbers = listOf("one", "two", "three", "four")
    println("Number of elements: ${numbers.size}")
    println("Third element: ${numbers[2]}")
    println("Fourth element: ${numbers[3]}")
    println("Index of element \"two\" ${numbers.indexOf("two")}")

    val bob = Person("Bob", 31)
    val people = listOf(Person("Adam", 20), bob, bob)
    val people2 = listOf(Person("Adam", 20), Person("Bob", 31), bob)
    println(people == people2)
    bob.age = 32
    println(people == people2)

    // mutableListOf
    val mutableNumbers = mutableListOf(1, 2, 3, 4)
    mutableNumbers.add(5)
    mutableNumbers.removeAt(1)
    mutableNumbers[0] = 0
    mutableNumbers.shuffle()
    println(mutableNumbers)

    // arrayListOf
    val arrayList = arrayListOf(1, 2, 3)
    print("ArrayList array: ")
    for (item in arrayList) print("$item ")
    println()
    arrayList += 9
    println("Tambahkan elemen 9 dalam arrayList: $arrayList")
    arrayList.reverse()
    println("Reverse arrayList: $arrayList")
    arrayList -= 1
    println("Remove last element in arrayList: $arrayList")
    arrayList += (1..5)
    println("Add range in arrayList: $arrayList")
}