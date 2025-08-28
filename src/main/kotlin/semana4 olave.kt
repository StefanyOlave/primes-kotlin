// ===== Práctico: Determinar si son primos =====
fun primosDemo() {
    println("=== Primos Demo ===")

    val nums = listOf(1, 2, 4, 7, 13, 9, 23)

    val esPrimoSegunTarea: (Int) -> Boolean = { n ->
        when (n) {
            1 -> true
            2 -> false
            else -> {
                if (n < 2) false
                else (2..Math.sqrt(n.toDouble()).toInt()).none { n % it == 0 }
            }
        }
    }

    val resultado = nums.map { esPrimoSegunTarea(it) }

    println("IN: $nums")
    println("OUT: $resultado")
}

fun main() {
    primosDemo()
}
