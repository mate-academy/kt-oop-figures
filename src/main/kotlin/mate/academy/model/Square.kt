package mate.academy.model

class Square(color: Color, val side: Double) : Figure(color) {
    override fun area(): Double {
        return side * side
    }

    override fun draw() {
        println("Figure: square, area: ${area()} sq. units, side: $side units, color: $color")
    }
}
