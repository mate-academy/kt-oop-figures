package mate.academy.model

import kotlin.math.PI

class Circle(color: Color, val radius: Double) : Figure(color) {
    override fun area(): Double {
        return radius * radius * PI
    }

    override fun draw() {
        println("Figure: circle, area: ${area()} sq. units, radius: $radius units, color: $color")
    }
}
