fun foo(): Boolean {
    val x: Double? = null; val y: Double? = null; return x == y
}

fun box(): String {
    foo()
    return "OK"
}
