fun main() {

    val circle = Circle(3, -1, 2)
    val rect = Rect(4,-3,4,2)
    val square = Square(2, 1, 4)

    println("Created figures:")
    println(circle)
    println(rect)
    println(square)

    println("Areas:")
    printArea(circle)
    printArea(rect)
    printArea(square)

    println("Resizing:")
    printResized(circle)
    printResized(rect)
    printResized(square)

    println("Moving:")
    printMoved(circle)
    printMoved(rect)
    printMoved(square)

    println("Rotating:")
    printRotated(circle)
    printRotated(rect)
    printRotated(square)

}

fun printArea(fig: Figure){
    println("${fig}, area: ${fig.area()}")
}

fun printResized(fig: Transforming){
    fig.resize(2)
    println("Resized: ${fig}")
}

fun printMoved(fig: Movable){
    fig.move(1, 2)
    println("Moved: ${fig}")
}

fun printRotated(fig: Transforming){
    val pX = 3
    val pY = -2
    fig.rotate(RotateDirection.Clockwise, pX, pY)
    println("Rotated Clockwise: ${fig}")
    fig.rotate(RotateDirection.CounterClockwise, pX, pY)
    fig.rotate(RotateDirection.CounterClockwise, pX, pY)
    println("Rotated CounterClockwise: ${fig}")
}