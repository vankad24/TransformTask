// сочетание определения класса и конструктора одновременно объявляет переменные и задаёт их значения
class Rect(var x: Int, var y: Int, var width: Int, var height: Int) : Movable, Figure(0), Transforming{

    var color: Int = -1 // при объявлении каждое поле нужно инициализировать

    lateinit var name: String // значение на момент определения неизвестно (только для объектных типов)
    // дополнительный конструктор вызывает основной
    constructor(rect: Rect) : this(rect.x, rect.y, rect.width, rect.height)

    // нужно явно указывать, что вы переопределяете метод
    override fun move(dx: Int, dy: Int) {
        x += dx; y += dy
    }

    // для каждого класса area() определяется по-своему
    override fun area(): Float = (width*height).toFloat() // требуется явное приведение к вещественному числу

    override fun resize(zoom: Int) {
        width *= zoom
        height += zoom
    }

    override fun rotate(direction: RotateDirection, centerX: Int, centerY: Int) {
        val distW = (width/ 2.0)
        val distH = (height/ 2.0)

        var cX = x + distW
        var cY = y - distH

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

        x = (cX - distH).toInt()
        y = (cY + distW).toInt()
        val t = width
        width = height
        height = t
    }

    override fun toString(): String {
        return "Rect: ($x, $y, $width, $height)"
    }
}