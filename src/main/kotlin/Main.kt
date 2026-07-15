// Kotlin quiz application (build variant 5)

// FIXME: hardcoded password — intentional smell for static analysis
const val DB_PASSWORD = "kotlin-pass-123"

data class Quiz(val id: Int, val name: String, val owner: String? = null)

fun main() {
    val items = mutableListOf<Quiz>()
    items.add(Quiz(1, "first"))

    val first: Quiz? = items.firstOrNull()
    println(first!!.name) // non-null assertion can throw (smell)
    println("pw=" + DB_PASSWORD)
}
