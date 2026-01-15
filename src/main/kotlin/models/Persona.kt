package models

/**
 * Classe base per a persones de la biblioteca.
 * Mostra l'ús d'herència al projecte (RA4.7).
 */
open class Persona(val id: String ,val nom: String) {
    protected val llibresPrestats: MutableList<Llibre> = mutableListOf()

    companion object {
        private var contador = 0

        fun generarId(): String {

            if (contador == 100) {
                println("Hi ha molts usuaris registrats.")
            } else {
                contador++
            }

            return contador.toString()
        }
    }

    class Lector(id: String, nom: String) : Persona(id, nom) {

        fun prestarLlibre(llib: Llibre): Unit {
            if (!llib.disponible) {
                println("No es pot prestar el llibre \"${llib.titol}\" perquè ja està prestat.")
                return
            }

            llib.prestar()
            llibresPrestats.add(llib)
            println("$nom ha prestat el llibre \"${llib.titol}\".")
        }

        fun retornarLlibre(llib: Llibre): Unit {
            if (llibresPrestats.contains(llib)) {
                llib.retornar()
                llibresPrestats.remove(llib)
                println("$nom ha retornat el llibre \"${llib.titol}\".")
            } else {
                println("$nom no té aquest llibre prestat.")
            }
        }

        fun llistarPrestecs() {
            if (llibresPrestats.isEmpty()) {
                println("$nom no té cap llibre prestat.")
            } else {
                println("Llibres prestats per $nom:")
                llibresPrestats.forEach { llibre ->
                    println(" - ${llibre.info()}")
                }
            }
        }
    }
}

