package mate.academy.model

sealed class Figure (val color: Color) {
    abstract fun area() : Double
    abstract fun draw()
}
