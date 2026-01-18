package main.kotlin

class Collections {
}

fun main() {
    // List
    val readOnlyShapes = listOf("triangle", "square", "circle")
    println(readOnlyShapes)
    println("The first item in the list is: ${readOnlyShapes[0]}")
    println("The first item in the list is: ${readOnlyShapes.first()}")
    println("The list has ${readOnlyShapes.count()} items")
    println("circle" in readOnlyShapes)


    val shapes: MutableList<String> = mutableListOf("square", "triangle", "circle")
    val shapesLocked: List<String> = shapes
    println(shapes)
    println(shapesLocked)
    shapes.add("pentagon")
    println(shapes)
    shapes.remove("pentagon")
    println(shapes)


    // Set
    val readOnlyFruit = setOf("apple", "banana", "cherry", "cherry")
    println(readOnlyFruit)
    println("This set has ${readOnlyFruit.count()} items")
    println("banana" in readOnlyFruit)

    val fruit: MutableSet<String> = mutableSetOf("apple", "banana", "cherry", "cherry")
    val fruitLocked: Set<String> = fruit
    println(fruitLocked)
    fruit.add("dragonfruit")
    println(fruit)

    fruit.remove("dragonfruit")
    println(fruit)


    // Map
    val readOnlyJuiceMenu = mapOf("apple" to 100, "kiwi" to 190, "orange" to 100)
    println(readOnlyJuiceMenu)
    println("The value of apple juice is: ${readOnlyJuiceMenu["apple"]}")
    println("The value of pineapple juice is: ${readOnlyJuiceMenu["pineapple"]}")
    println("This map has ${readOnlyJuiceMenu.count()} key-value pairs")
    println(readOnlyJuiceMenu.containsKey("kiwi"))
    println(readOnlyJuiceMenu.keys)
    println(readOnlyJuiceMenu.values)
    println("orange" in readOnlyJuiceMenu.keys)
    println(200 in readOnlyJuiceMenu.values)

    val juiceMenu: MutableMap<String, Int> = mutableMapOf("apple" to 100, "kiwi" to 190, "orange" to 100)
    println(juiceMenu)

    val juiceMenuLocked: Map<String, Int> = juiceMenu
    println(juiceMenuLocked)

    juiceMenu["coconut"] = 150
    println(juiceMenu)

    juiceMenu.remove("orange")
    println(juiceMenu)


}
