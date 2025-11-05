import kotlin.random.Random

fun main() {
    carregarHabitacions()
    menu()
}

fun menu(){
    while (true) {
        println(
                """
          #####                                 #     #                        
         #     # #    # #####  ###### #####     ##   ##   ##   #####  #  ####  
         #       #    # #    # #      #    #    # # # #  #  #  #    # # #    # 
          #####  #    # #    # #####  #    #    #  #  # #    # #    # # #    # 
               # #    # #####  #      #####     #     # ###### #####  # #    # 
         #     # #    # #      #      #   #     #     # #    # #   #  # #    # 
          #####   ####  #      ###### #    #    #     # #    # #    # #  ####  
                                                                               
                                      #####  #                                                             
                                     #     # #    #                                                        
                                     #       #    #                                                        
                                     ######  #    #                                                        
                                     #     # #######                                                       
                                     #     #      #                                                        
                                      #####       #                                                        
                """.trimIndent()
        )
        println("🎮 MENÚ PRINCIPAL")
        println("1. Veure l’estat d’ocupació del castell \uD83C\uDFF0")
        println("2. Veure personatges no allotjats ")
        println("3. Allotjar un personatge \uD83D\uDC51")
        println("0. Sortir")
        print("Tria una opció: ")

        when (readLine()!!.toIntOrNull()) {
            1 -> estatOcupacio()
            2 -> personatgesNoAllotjats()
            3 -> allotjarPersonatge()
            0 -> return
            else -> println("Opció no vàlida. ❌")
        }
        println()
    }
}

fun estatOcupacio() {
    println("\n\uD83C\uDFF0 Estat actual del Castell:\n")
    for (planta in plantes.sortedByDescending { it.estrelles }) {
        val ocupades = habitacions.count { it.planta == planta.nom && it.ocupant != null }
        val disponibles = planta.habitacions - ocupades
        println("- ${planta.nom}:")
        println("❌   Ocupades: $ocupades")
        println("✅   Disponibles: $disponibles/${planta.habitacions}")
    }
}

fun personatgesNoAllotjats() {
    for (p in personatges) {
        if (!p.allotjat) {
            println("${p.nom}, ❌ està allotjat")
        } else {
            println("Tots els personatges estan allotjats! ✅")
        }
    }
}

fun ferOperacions(numPreguntes: Int): Int {
    var correctes = 0
    for (i in 1..numPreguntes) {
        val a = Random.nextInt(1, 99)
        val b = Random.nextInt(1, 99)
        val operador = if(Random.nextBoolean()){
            "+"
        } else {
            "-"
        }
        val resultat = if(operador == "+"){
            a + b
        }else {
            a - b
        }

        print("Pregunta $i: $a $operador $b = ")
        val resposta = readLine()!!.toInt()

        if (resposta == resultat) {
            println("✅ Correcte!")
            correctes++
        } else {
            println("❌ Incorrecte. El resultat era $resultat.")
        }
    }
    return correctes
}

fun allotjarPersonatge() {
    var pendents = mutableListOf<Personatge>()
    for (p in personatges) {
        if (!p.allotjat) {
            pendents.add(p)
        }
    }
    println("A quin personatge vols allotjar?")
    for (i in 0 until pendents.size) {
        println("${i + 1}. ${pendents[i].nom}")
    }

    print("Tria el número: ")
    val eleccio = readLine()!!.toInt()
    if (eleccio == null || eleccio < 1 || eleccio > pendents.size) {
        println("Personatge no vàlid. ❌")
        return
    }

    val personatge = pendents[eleccio - 1]

    var millorPlanta: Planta? = null
    var maxEstrelles = 0
    for (planta in plantes) {
        var teHabitacioLliure = false
        for (h in habitacions) {
            if (h.planta == planta.nom && h.ocupant == null) {
                teHabitacioLliure = true
            }
        }

        if (teHabitacioLliure && planta.estrelles > maxEstrelles) {
            millorPlanta = planta
            maxEstrelles = planta.estrelles
        }
    }

    if (millorPlanta == null) {
        println("No hi ha habitacions disponibles. ❌")
        return
    }

    println("Per allotjar-te hauràs de respondre unes preguntes correctament! ➕➖")

    val correctes = ferOperacions(millorPlanta.estrelles)

    if (correctes == 0) {
        println("❌ No has encertat cap pregunta. No pots allotjar-te.")
        return
    }
    var plantaFinal: Planta? = null
    var estrellesBuscades = correctes

    while (plantaFinal == null && estrellesBuscades > 0) {
        for (planta in plantes) {
            if (planta.estrelles == estrellesBuscades) {
                for (h in habitacions) {
                    if (h.planta == planta.nom && h.ocupant == null) {
                        plantaFinal = planta
                        break
                    }
                }
            }
            if (plantaFinal != null) break
        }
        if (plantaFinal == null) {
            estrellesBuscades--
        }
    }

    if (plantaFinal == null) {
        println("No hi ha cap habitació disponible per aquest nivell. ❌")
        return
    }

    for (h in habitacions) {
        if (h.planta == plantaFinal.nom && h.ocupant == null) {
            h.ocupant = personatge.nom
            personatge.allotjat = true
            println("${personatge.nom} ha estat allotjat a ${plantaFinal.nom}")
            break
        }
    }
}
