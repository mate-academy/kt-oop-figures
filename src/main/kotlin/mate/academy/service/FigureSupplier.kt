package mate.academy.service

import mate.academy.model.Circle
import mate.academy.model.Color
import mate.academy.model.Figure
import mate.academy.model.IsoscelesTrapezoid
import mate.academy.model.Rectangle
import mate.academy.model.RightTriangle
import mate.academy.model.Square
import kotlin.random.Random

const val LIMIT = 100.00
const val IMPLEMENTATION_NUMBER = 5
const val RADIUS = 10.00
const val ZERO = 0
const val ONE = 1
const val TWO = 2
const val THREE = 3

class FigureSupplier {
    fun getRandomFigure(): Figure {
        val color = ColorSupplier().getRandomColor()
        val randomFigure = Random.nextInt(IMPLEMENTATION_NUMBER)
        return when (randomFigure) {
            ZERO -> Circle(color, Random.nextDouble(LIMIT))
            ONE -> IsoscelesTrapezoid(color, Random.nextDouble(LIMIT),
                                      Random.nextDouble(LIMIT), Random.nextDouble(LIMIT))
            TWO -> Rectangle(color, Random.nextDouble(LIMIT), Random.nextDouble(LIMIT))
            THREE -> RightTriangle(color, Random.nextDouble(LIMIT), Random.nextDouble(LIMIT))
            else -> Square(color, Random.nextDouble(LIMIT))
        }
    }

    fun getDefaultFigure() : Figure = Circle(Color.WHITE, RADIUS)
}
