// TARGET_BACKEND: JVM

class A(private val x: Int) {
    fun check(other: A?, condition: Boolean) {
        if (condition) {
            other!!.x
        }
    }
}

fun box(): String {
    try {
        A(1).check(null,true)
    } catch (_: NullPointerException) {
        return "OK"
    }
    return "FAIL"
}
