package main.kotlin

class Collections {
}

fun main() {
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

}
