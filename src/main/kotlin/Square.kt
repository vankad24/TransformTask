class Square(var x: Int, var y:Int, var width:Int): Movable, Figure(0), Transforming {
    override fun move(dx: Int, dy: Int) {
        x += dx; y += dy
    }

    override fun area(): Float = (width * width).toFloat()

    override fun resize(zoom: Int) {
        width *= zoom
    }

    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        val dist = (width/ 2.0)

        var cX = x + dist
        var cY = y - dist

        val x1 = cX - centerX
        val y1 = cY - centerY

        cX = centerX.toDouble()
        cY = centerY.toDouble()

        if (direction == RotateDirection.Clockwise) {
            cX += y1
            cY -= x1
        } else if (direction == RotateDirection.CounterClockwise){
            cX -= y1
            cY += x1
        }
        x = (cX - dist).toInt()
        y = (cY + dist).toInt()
    }

    override fun toString(): String {
        return "Square: ($x, $y, $width)"
    }
}