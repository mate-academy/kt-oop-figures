package mate.academy.model

class IsoscelesTrapezoid(color: Color,
                         val baseA: Double,
                         val baseB: Double,
                         val height: Double) : Figure(color) {
    override fun area(): Double {
        return ( baseA + baseB ) / 2 * height
    }

    override fun draw() {
        println("Figure: isosceles trapezoid, area: ${area()} sq. units, " +
                "base a: $baseA units, base b: $baseB units, height: $height units, color: $color")
    }
}
