//Carrega d'habitacions
data class Habitacio(
    val id: Int,
    val planta: String,
    val estrelles: Int,
    var ocupant: String? = null
)

val habitacions = mutableListOf<Habitacio>()

fun carregarHabitacions() {
    var idCounter = 1
    for (planta in plantes) {
        repeat(planta.habitacions) {
            habitacions.add(Habitacio(idCounter++, planta.nom, planta.estrelles, null))
        }
    }
}