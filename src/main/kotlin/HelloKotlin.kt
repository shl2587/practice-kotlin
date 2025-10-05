package main.kotlin

class HelloKotlin {

}

fun main() {
    val name: String = "Kotlin";
    val popcorn = 5
    val hotDog = 7
    var customers = 10

    customers = 8
    println("customers : $customers")
    println("Hello, world!")

    println("There are $customers customers")
    println("There are ${customers + 1} customers")

}

fun string() {
    val name = "Mary"
    val age = 20
    println("$name is $age years old")
}