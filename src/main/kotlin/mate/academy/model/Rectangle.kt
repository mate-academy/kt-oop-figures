package mate.academy.model

class Rectangle(color: Color, val a: Double, val b: Double) : Figure(color) {
    override fun area(): Double {
        return a * b
    }

    override fun draw() {
        println("Figure: rectangle, area: ${area()} sq. units, " +
                "side A: $a units, side B: $b units, color: $color")
    }
}
