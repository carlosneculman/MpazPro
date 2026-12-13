package cl.duoc.mpazpro.domain

fun aplicarProgreso(lecciones: List<Leccion>, completadas: Set<Int>): List<Leccion> =
    lecciones.mapIndexed { i, leccion ->
        val estado = when {
            leccion.numero in completadas -> EstadoLeccion.COMPLETADA
            i == 0 || lecciones[i - 1].numero in completadas -> EstadoLeccion.EN_CURSO
            else -> EstadoLeccion.BLOQUEADA
        }
        leccion.copy(estado = estado)
    }
