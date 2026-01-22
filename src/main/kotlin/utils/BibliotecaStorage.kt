package utils

import core.Biblioteca
import models.Llibre
import models.Persona
import java.io.File

object BibliotecaStorage {
    private const val FILE_NAME = "persistencia.txt"

    fun guardar(biblioteca: Biblioteca): Unit {
        val file = File(FILE_NAME)
        val builder = StringBuilder()

        biblioteca.cataleg.forEach {
            builder.appendLine("${it.id};${it.titol};${it.autor};${it.prestat}")
        }

        biblioteca.lectors.forEach {
            builder.appendLine("${it.id};${it.nom}")
        }

        file.writeText(builder.toString())
    }

    fun carregar(): Biblioteca {
        val biblioteca = Biblioteca()

        val file = File(FILE_NAME)

        if (!file.exists()) {
            return biblioteca
        }

        file.forEachLine { line ->
            val parts = line.split(";")

            if (parts.size == 4) {
                biblioteca.cataleg.add(Llibre(parts[0], parts[1], parts[2], parts[3].toBoolean()))
            }

            if (parts.size == 2) {
                biblioteca.lectors.add(Persona.Lector(parts[0], parts[1]))
            }
        }
        return biblioteca
    }

}