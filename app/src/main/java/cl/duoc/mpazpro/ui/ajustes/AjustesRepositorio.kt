package cl.duoc.mpazpro.ui.ajustes

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import cl.duoc.mpazpro.domain.Materia
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

private const val PREFS_AJUSTES_NAME = "mpazpro_ajustes_v2"

fun String.capitalizarNombre(): String {
    val limpio = trim().ifBlank { "Bruno" }
    return limpio.replaceFirstChar { it.uppercase() }
}

enum class MascotaTipo(
    val etiqueta: String,
    val articulo: String,
    val emoji: String,
    val sonido: String
) {
    GATO("Gato", "el gato", "🐱", "¡Miau!"),
    PERRO("Perro", "el perro", "🐶", "¡Guau!"),
    HAMSTER("Hámster", "el hámster", "🐹", "¡Hola!"),
    CUY("Cuy", "el cuy", "🦫", "¡Cui cui!"),
    LORO("Loro", "el loro", "🦜", "¡Hola amigo!");

    companion object {
        fun porEmoji(emoji: String): MascotaTipo? = entries.firstOrNull { it.emoji == emoji }
    }
}

enum class FiestaChile(
    val titulo: String,
    val fecha: String,
    val emoji: String
) {
    FIESTAS_PATRIAS("Fiestas Patrias", "18 y 19 sept.", "🇨🇱"),
    LA_TIRANA("La Tirana", "julio", "🎭"),
    TAPATI_RAPA_NUI("Tapati Rapa Nui", "febrero", "🌺"),
    WE_TRIPANTU("We Tripantu", "junio", "🌅"),
    CUASIMODO("Cuasimodo", "tras Semana Santa", "👒"),
    CHILOE("Chiloé", "enero y febrero", "⛵")
}

enum class EstiloTraje(
    val titulo: String,
    val etiquetaSuperior: String,
    val nombreGorro: String,
    val nombrePolera: String,
    val nombreZapatos: String,
    val emojiGorro: String,
    val emojiPolera: String,
    val emojiZapatos: String
) {
    MASCULINO(
        titulo = "Masculino ♂️",
        etiquetaSuperior = "Poncho / Traje",
        nombreGorro = "Chupalla de paja",
        nombrePolera = "Chamanto tradicional",
        nombreZapatos = "Botas de cuero",
        emojiGorro = "👒",
        emojiPolera = "🧥",
        emojiZapatos = "👢"
    ),
    FEMENINO(
        titulo = "Femenino ♀️",
        etiquetaSuperior = "Vestido / Traje",
        nombreGorro = "Flores tradicionales en el pelo",
        nombrePolera = "Vestido floreado con delantal",
        nombreZapatos = "Zapatos tradicionales",
        emojiGorro = "🌺",
        emojiPolera = "👗",
        emojiZapatos = "👠"
    )
}

data class DetalleTraje(
    val tituloGorro: String,
    val descripcionGorro: String,
    val emojiGorro: String,
    val tituloPrenda: String,
    val descripcionPrenda: String,
    val emojiPrenda: String,
    val tituloCalzado: String,
    val descripcionCalzado: String,
    val emojiCalzado: String
)

fun detalleTrajeDe(fiesta: FiestaChile, estilo: EstiloTraje): DetalleTraje {
    val masc = estilo == EstiloTraje.MASCULINO
    return when (fiesta) {
        FiestaChile.FIESTAS_PATRIAS -> if (masc) {
            DetalleTraje(
                "Gorro", "Chupalla de paja con cinta tricolor", "👒",
                "Poncho / Manta", "Chamanto huaso con banderita", "🧥",
                "Calzado", "Botas corraleras cafés", "👢"
            )
        } else {
            DetalleTraje(
                "Tocado", "Corona de copihues y flores", "🌺",
                "Vestido", "Vestido floreado con delantal blanco", "👗",
                "Calzado", "Zapatos negros tradicionales", "👠"
            )
        }
        FiestaChile.LA_TIRANA -> if (masc) {
            DetalleTraje(
                "Corona", "Máscara y corona de Diablada", "🎭",
                "Traje ceremonial", "Pechera bordada y capa roja", "🧣",
                "Calzado", "Botas altas de baile nortino", "👢"
            )
        } else {
            DetalleTraje(
                "Diadema", "Diadema andina con plumas", "👑",
                "Traje ceremonial", "Pollera bordada y capa brillante", "👗",
                "Calzado", "Botines festivos bordados", "🥾"
            )
        }
        FiestaChile.TAPATI_RAPA_NUI -> if (masc) {
            DetalleTraje(
                "Tocado", "Hau tradicional de plumas", "🪶",
                "Atuendo", "Collar de flores y falda polinésica", "🌺",
                "Calzado", "Tobilleras tejidas con plumas", "🩴"
            )
        } else {
            DetalleTraje(
                "Corona", "Corona de plumas con flor de hibisco", "🌺",
                "Atuendo", "Collar floral y falda tropical", "🌸",
                "Calzado", "Tobilleras florales tejidas", "🩴"
            )
        }
        FiestaChile.WE_TRIPANTU -> if (masc) {
            DetalleTraje(
                "Cintillo", "Trarilonko tejido mapuche", "🎀",
                "Poncho", "Maküñ negro con grecas y kultrún", "🥁",
                "Calzado", "Calzado oscuro tradicional", "👞"
            )
        } else {
            DetalleTraje(
                "Cintillo", "Trarilonko con detalles de plata", "✨",
                "Vestimenta", "Küpam con trapelakucha y kultrún", "🥁",
                "Calzado", "Calzado oscuro tradicional", "👞"
            )
        }
        FiestaChile.CUASIMODO -> if (masc) {
            DetalleTraje(
                "Gorro", "Chupalla con pañuelo blanco", "👒",
                "Capa", "Esclavina blanca con cruz dorada", "🕊️",
                "Calzado", "Botines festivos tradicionales", "👢"
            )
        } else {
            DetalleTraje(
                "Pañuelo", "Pañuelo blanco con lazo amarillo", "🌼",
                "Capa y vestido", "Esclavina festiva con cruz dorada", "👗",
                "Calzado", "Zapatos claros de fiesta", "👠"
            )
        }
        FiestaChile.CHILOE -> if (masc) {
            DetalleTraje(
                "Gorro", "Gorro chilote de lana con pompón", "🧶",
                "Poncho", "Poncho de lana cruda y barquito", "⛵",
                "Calzado", "Botas abrigadas de cuero", "🥾"
            )
        } else {
            DetalleTraje(
                "Gorro", "Gorro tejido abrigado con pompón", "🧶",
                "Poncho y falda", "Chal de lana cruda con canastita", "🧺",
                "Calzado", "Botas abrigadas de lana", "🥾"
            )
        }
    }
}

enum class TemaPantalla(val titulo: String) {
    NORMAL("Normal"),
    OSCURO("Oscuro"),
    CONTRASTE("Contraste"),
    INVERTIDO("Invertido")
}

enum class FiltroColor(val titulo: String) {
    SIN_FILTRO("Sin filtro"),
    ROJO_VERDE("Rojo-verde"),
    AZUL_AMARILLO("Azul-amarillo"),
    GRISES("Monocromático (Grises)")
}

data class AjustesEstado(
    val mascota: MascotaTipo = MascotaTipo.CUY,
    val nombreMascota: String = "Bruno",
    val fiestaSeleccionada: FiestaChile = FiestaChile.FIESTAS_PATRIAS,
    val estiloTraje: EstiloTraje = EstiloTraje.MASCULINO,
    val vestirSoloEnFiesta: Boolean = true,
    val gorroPuesto: Boolean = true,
    val poleraPuesta: Boolean = true,
    val zapatosPuestos: Boolean = true,
    val lecturaVozAlta: Boolean = true,
    val comandosVoz: Boolean = true,
    val recordatorioEstudio: Boolean = false,
    val escalaTexto: Float = 1.0f,
    val tema: TemaPantalla = TemaPantalla.NORMAL,
    val filtroColor: FiltroColor = FiltroColor.SIN_FILTRO,
    val subtitulosYSenas: Boolean = true,
    val avisosVibracionYLuz: Boolean = true,
    val colorFondoPersonalizado: Int? = null,
    val colorLenguaje: Int? = null,
    val colorMatematicas: Int? = null,
    val colorHistoria: Int? = null,
    val colorCiencias: Int? = null,
    // Nuevas funciones de accesibilidad avanzada
    val audioAlIngresar: Boolean = false,
    val tocaYEscucha: Boolean = false,
    val vozEstiloLoquendo: Boolean = true,
    val filtroMiopia: Boolean = false,
    val filtroAutismo: Boolean = false
) {
    val nombreMascotaFormateado: String
        get() = nombreMascota.capitalizarNombre()

    val descripcionMascota: String
        get() = "$nombreMascotaFormateado ${mascota.articulo}"

    val escalaTextoEfectiva: Float
        get() = if (filtroMiopia) (escalaTexto + 0.18f).coerceAtMost(1.50f) else escalaTexto

    val etiquetaTamanoLetra: String
        get() = when {
            escalaTextoEfectiva < 0.95f -> "Letra chica"
            escalaTextoEfectiva > 1.12f -> "Letra grande"
            else -> "Letra mediana"
        }

    val resumenModoInclusivo: String
        get() {
            val extras = buildList {
                if (tocaYEscucha) add("Toca y escucha")
                if (filtroAutismo) add("Autismo")
                if (filtroMiopia) add("Miopía")
                if (filtroColor != FiltroColor.SIN_FILTRO) add(filtroColor.titulo)
            }
            return if (extras.isEmpty()) {
                "$etiquetaTamanoLetra · Tema ${tema.titulo.lowercase()}"
            } else {
                extras.joinToString(" · ")
            }
        }

    val tieneColoresPersonalizados: Boolean
        get() = colorFondoPersonalizado != null ||
                colorLenguaje != null ||
                colorMatematicas != null ||
                colorHistoria != null ||
                colorCiencias != null

    fun colorPersonalizadoDe(materia: Materia): Color? {
        val argb = when (materia) {
            Materia.LENGUAJE -> colorLenguaje
            Materia.MATEMATICAS -> colorMatematicas
            Materia.HISTORIA -> colorHistoria
            Materia.CIENCIAS -> colorCiencias
        }
        return argb?.let { Color(it) }
    }
}

fun leerEstadoAjustesSnapshot(context: Context): AjustesEstado {
    val prefs = context.applicationContext.getSharedPreferences(PREFS_AJUSTES_NAME, Context.MODE_PRIVATE)
    return cargarAjustesDesdePrefs(prefs)
}

private fun cargarEstiloSeguro(valor: String?): EstiloTraje = when (valor) {
    "HUASO", EstiloTraje.MASCULINO.name -> EstiloTraje.MASCULINO
    "CHINA_HUASA", EstiloTraje.FEMENINO.name -> EstiloTraje.FEMENINO
    else -> EstiloTraje.MASCULINO
}

private fun leerColorOpcional(prefs: SharedPreferences, key: String): Int? {
    val valor = prefs.getInt(key, 0)
    return if (valor == 0) null else valor
}

private fun cargarAjustesDesdePrefs(prefs: SharedPreferences): AjustesEstado {
    return AjustesEstado(
        mascota = runCatching {
            MascotaTipo.valueOf(prefs.getString("mascota", MascotaTipo.CUY.name)!!)
        }.getOrDefault(MascotaTipo.CUY),
        nombreMascota = (prefs.getString("nombre_mascota", "Bruno") ?: "Bruno").capitalizarNombre(),
        fiestaSeleccionada = runCatching {
            FiestaChile.valueOf(prefs.getString("fiesta_chile", FiestaChile.FIESTAS_PATRIAS.name)!!)
        }.getOrDefault(FiestaChile.FIESTAS_PATRIAS),
        estiloTraje = cargarEstiloSeguro(prefs.getString("estilo_traje", EstiloTraje.MASCULINO.name)),
        vestirSoloEnFiesta = prefs.getBoolean("solo_en_fiesta", true),
        gorroPuesto = prefs.getBoolean("pieza_gorro", true),
        poleraPuesta = prefs.getBoolean("pieza_polera", true),
        zapatosPuestos = prefs.getBoolean("pieza_zapatos", true),
        lecturaVozAlta = prefs.getBoolean("lectura_voz_alta", true),
        comandosVoz = prefs.getBoolean("comandos_voz", true),
        recordatorioEstudio = prefs.getBoolean("recordatorio_estudio", false),
        escalaTexto = prefs.getFloat("escala_texto", 1.0f),
        tema = runCatching {
            TemaPantalla.valueOf(prefs.getString("tema_pantalla", TemaPantalla.NORMAL.name)!!)
        }.getOrDefault(TemaPantalla.NORMAL),
        filtroColor = runCatching {
            FiltroColor.valueOf(prefs.getString("filtro_color", FiltroColor.SIN_FILTRO.name)!!)
        }.getOrDefault(FiltroColor.SIN_FILTRO),
        subtitulosYSenas = prefs.getBoolean("subtitulos_senas", true),
        avisosVibracionYLuz = prefs.getBoolean("vibracion_luz", true),
        colorFondoPersonalizado = leerColorOpcional(prefs, "color_fondo_custom"),
        colorLenguaje = leerColorOpcional(prefs, "color_materia_lenguaje"),
        colorMatematicas = leerColorOpcional(prefs, "color_materia_matematicas"),
        colorHistoria = leerColorOpcional(prefs, "color_materia_historia"),
        colorCiencias = leerColorOpcional(prefs, "color_materia_ciencias"),
        audioAlIngresar = prefs.getBoolean("audio_al_ingresar", false),
        tocaYEscucha = prefs.getBoolean("toca_y_escucha", false),
        vozEstiloLoquendo = prefs.getBoolean("voz_loquendo", true),
        filtroMiopia = prefs.getBoolean("filtro_miopia", false),
        filtroAutismo = prefs.getBoolean("filtro_autismo", false)
    )
}

class AjustesRepositorio(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_AJUSTES_NAME, Context.MODE_PRIVATE)

    private val _estado = MutableStateFlow(cargarAjustesDesdePrefs(prefs))
    val estado: StateFlow<AjustesEstado> = _estado.asStateFlow()

    private fun actualizar(bloque: (AjustesEstado) -> AjustesEstado) {
        val nuevo = bloque(_estado.value)
        _estado.value = nuevo
        prefs.edit()
            .putString(KEY_MASCOTA, nuevo.mascota.name)
            .putString(KEY_NOMBRE_MASCOTA, nuevo.nombreMascota.capitalizarNombre())
            .putString(KEY_FIESTA, nuevo.fiestaSeleccionada.name)
            .putString(KEY_ESTILO_TRAJE, nuevo.estiloTraje.name)
            .putBoolean(KEY_SOLO_EN_FIESTA, nuevo.vestirSoloEnFiesta)
            .putBoolean(KEY_GORRO, nuevo.gorroPuesto)
            .putBoolean(KEY_POLERA, nuevo.poleraPuesta)
            .putBoolean(KEY_ZAPATOS, nuevo.zapatosPuestos)
            .putBoolean(KEY_TTS, nuevo.lecturaVozAlta)
            .putBoolean(KEY_VOZ, nuevo.comandosVoz)
            .putBoolean(KEY_RECORDATORIO, nuevo.recordatorioEstudio)
            .putFloat(KEY_ESCALA_TEXTO, nuevo.escalaTexto)
            .putString(KEY_TEMA, nuevo.tema.name)
            .putString(KEY_FILTRO_COLOR, nuevo.filtroColor.name)
            .putBoolean(KEY_SUBTITULOS, nuevo.subtitulosYSenas)
            .putBoolean(KEY_VIBRACION_LUZ, nuevo.avisosVibracionYLuz)
            .putInt(KEY_COLOR_FONDO, nuevo.colorFondoPersonalizado ?: 0)
            .putInt(KEY_COLOR_LENGUAJE, nuevo.colorLenguaje ?: 0)
            .putInt(KEY_COLOR_MATEMATICAS, nuevo.colorMatematicas ?: 0)
            .putInt(KEY_COLOR_HISTORIA, nuevo.colorHistoria ?: 0)
            .putInt(KEY_COLOR_CIENCIAS, nuevo.colorCiencias ?: 0)
            .putBoolean(KEY_AUDIO_INGRESAR, nuevo.audioAlIngresar)
            .putBoolean(KEY_TOCA_ESCUCHA, nuevo.tocaYEscucha)
            .putBoolean(KEY_VOZ_LOQUENDO, nuevo.vozEstiloLoquendo)
            .putBoolean(KEY_FILTRO_MIOPIA, nuevo.filtroMiopia)
            .putBoolean(KEY_FILTRO_AUTISMO, nuevo.filtroAutismo)
            .apply()
    }

    fun guardarMascota(tipo: MascotaTipo, nombre: String) = actualizar {
        it.copy(mascota = tipo, nombreMascota = nombre.capitalizarNombre())
    }
    fun elegirFiesta(fiesta: FiestaChile) = actualizar { it.copy(fiestaSeleccionada = fiesta) }
    fun elegirEstiloTraje(estilo: EstiloTraje) = actualizar { it.copy(estiloTraje = estilo) }
    fun setVestirSoloEnFiesta(activo: Boolean) = actualizar { it.copy(vestirSoloEnFiesta = activo) }
    fun setPiezasTraje(gorro: Boolean, polera: Boolean, zapatos: Boolean) = actualizar {
        it.copy(gorroPuesto = gorro, poleraPuesta = polera, zapatosPuestos = zapatos)
    }
    fun setLecturaVozAlta(activo: Boolean) = actualizar { it.copy(lecturaVozAlta = activo) }
    fun setComandosVoz(activo: Boolean) = actualizar { it.copy(comandosVoz = activo) }
    fun setRecordatorioEstudio(activo: Boolean) = actualizar { it.copy(recordatorioEstudio = activo) }
    fun setEscalaTexto(escala: Float) = actualizar { it.copy(escalaTexto = escala.coerceIn(0.85f, 1.35f)) }
    fun elegirTema(tema: TemaPantalla) = actualizar {
        it.copy(tema = tema, colorFondoPersonalizado = null, filtroAutismo = false)
    }
    fun elegirFiltroColor(filtro: FiltroColor) = actualizar { it.copy(filtroColor = filtro) }
    fun setSubtitulosYSenas(activo: Boolean) = actualizar { it.copy(subtitulosYSenas = activo) }
    fun setAvisosVibracionYLuz(activo: Boolean) = actualizar { it.copy(avisosVibracionYLuz = activo) }

    // Nuevos setters de accesibilidad avanzada
    fun setAudioAlIngresar(activo: Boolean) = actualizar { it.copy(audioAlIngresar = activo) }
    fun setTocaYEscucha(activo: Boolean) = actualizar { it.copy(tocaYEscucha = activo) }
    fun setVozEstiloLoquendo(activo: Boolean) = actualizar { it.copy(vozEstiloLoquendo = activo) }
    fun setFiltroMiopia(activo: Boolean) = actualizar { it.copy(filtroMiopia = activo) }
    fun setFiltroAutismo(activo: Boolean) = actualizar {
        it.copy(
            filtroAutismo = activo,
            filtroColor = if (activo) FiltroColor.SIN_FILTRO else it.filtroColor
        )
    }

    fun guardarColorFondo(color: Color?) = actualizar {
        it.copy(
            colorFondoPersonalizado = color?.toArgb(),
            tema = if (color != null) TemaPantalla.NORMAL else it.tema,
            filtroColor = if (color != null) FiltroColor.SIN_FILTRO else it.filtroColor,
            filtroAutismo = if (color != null) false else it.filtroAutismo
        )
    }

    fun guardarColorMateria(materia: Materia, color: Color?) = actualizar {
        val argb = color?.toArgb()
        when (materia) {
            Materia.LENGUAJE -> it.copy(colorLenguaje = argb)
            Materia.MATEMATICAS -> it.copy(colorMatematicas = argb)
            Materia.HISTORIA -> it.copy(colorHistoria = argb)
            Materia.CIENCIAS -> it.copy(colorCiencias = argb)
        }
    }

    fun restablecerColores() = actualizar {
        it.copy(
            colorFondoPersonalizado = null,
            colorLenguaje = null,
            colorMatematicas = null,
            colorHistoria = null,
            colorCiencias = null
        )
    }

    private companion object {
        const val KEY_MASCOTA = "mascota"
        const val KEY_NOMBRE_MASCOTA = "nombre_mascota"
        const val KEY_FIESTA = "fiesta_chile"
        const val KEY_ESTILO_TRAJE = "estilo_traje"
        const val KEY_SOLO_EN_FIESTA = "solo_en_fiesta"
        const val KEY_GORRO = "pieza_gorro"
        const val KEY_POLERA = "pieza_polera"
        const val KEY_ZAPATOS = "pieza_zapatos"
        const val KEY_TTS = "lectura_voz_alta"
        const val KEY_VOZ = "comandos_voz"
        const val KEY_RECORDATORIO = "recordatorio_estudio"
        const val KEY_ESCALA_TEXTO = "escala_texto"
        const val KEY_TEMA = "tema_pantalla"
        const val KEY_FILTRO_COLOR = "filtro_color"
        const val KEY_SUBTITULOS = "subtitulos_senas"
        const val KEY_VIBRACION_LUZ = "vibracion_luz"
        const val KEY_COLOR_FONDO = "color_fondo_custom"
        const val KEY_COLOR_LENGUAJE = "color_materia_lenguaje"
        const val KEY_COLOR_MATEMATICAS = "color_materia_matematicas"
        const val KEY_COLOR_HISTORIA = "color_materia_historia"
        const val KEY_COLOR_CIENCIAS = "color_materia_ciencias"
        const val KEY_AUDIO_INGRESAR = "audio_al_ingresar"
        const val KEY_TOCA_ESCUCHA = "toca_y_escucha"
        const val KEY_VOZ_LOQUENDO = "voz_loquendo"
        const val KEY_FILTRO_MIOPIA = "filtro_miopia"
        const val KEY_FILTRO_AUTISMO = "filtro_autismo"
    }
}

fun generarColorSchemeInclusivo(estado: AjustesEstado): ColorScheme {
    // 1. Filtros de daltonismo y monocromático
    when (estado.filtroColor) {
        FiltroColor.GRISES -> {
            return if (estado.tema == TemaPantalla.OSCURO || estado.tema == TemaPantalla.CONTRASTE) {
                darkColorScheme(
                    primary = Color(0xFFD1D5DB),
                    onPrimary = Color.Black,
                    secondary = Color(0xFF9CA3AF),
                    background = Color(0xFF18181B),
                    onBackground = Color(0xFFF4F4F5),
                    surface = Color(0xFF27272A),
                    onSurface = Color(0xFFF4F4F5)
                )
            } else {
                lightColorScheme(
                    primary = Color(0xFF3F3F46),
                    onPrimary = Color.White,
                    secondary = Color(0xFF71717A),
                    background = Color(0xFFF4F4F5),
                    onBackground = Color(0xFF18181B),
                    surface = Color.White,
                    onSurface = Color(0xFF18181B)
                )
            }
        }
        FiltroColor.ROJO_VERDE -> {
            return if (estado.tema == TemaPantalla.OSCURO) {
                darkColorScheme(
                    primary = Color(0xFF56B4E9),
                    onPrimary = Color.Black,
                    secondary = Color(0xFFE69F00),
                    background = Color(0xFF121821),
                    onBackground = Color.White,
                    surface = Color(0xFF1C2533),
                    onSurface = Color.White
                )
            } else {
                lightColorScheme(
                    primary = Color(0xFF0072B2),
                    onPrimary = Color.White,
                    secondary = Color(0xFFE69F00),
                    background = Color(0xFFF7FAFC),
                    onBackground = Color(0xFF0F172A),
                    surface = Color.White,
                    onSurface = Color(0xFF0F172A)
                )
            }
        }
        FiltroColor.AZUL_AMARILLO -> {
            return lightColorScheme(
                primary = Color(0xFFD81B60),
                onPrimary = Color.White,
                secondary = Color(0xFF00897B),
                background = Color(0xFFFAF8F5),
                onBackground = Color(0xFF1A1A1A),
                surface = Color.White,
                onSurface = Color(0xFF1A1A1A)
            )
        }
        FiltroColor.SIN_FILTRO -> Unit
    }

    // 2. Filtro para Autismo (TEA): paleta suave y relajante de baja estimulación visual
    if (estado.filtroAutismo) {
        return lightColorScheme(
            primary = Color(0xFF4A7C7E),        // Verde azulado suave
            onPrimary = Color.White,
            secondary = Color(0xFF8FB3AD),      // Menta pastel apagado
            onSecondary = Color(0xFF1F2E2E),
            background = Color(0xFFF2F6F4),     // Gris-salvia muy claro y descansado
            onBackground = Color(0xFF283635),   // Carbón suave (evita contraste agresivo)
            surface = Color(0xFFFAFDFC),
            onSurface = Color(0xFF283635),
            surfaceVariant = Color(0xFFE3ECE9),
            onSurfaceVariant = Color(0xFF3E4E4D)
        )
    }

    // 3. Color de fondo personalizado
    if (estado.tema == TemaPantalla.NORMAL && estado.colorFondoPersonalizado != null) {
        val fondoCustom = Color(estado.colorFondoPersonalizado)
        val textoSobreFondo = if (fondoCustom.luminance() > 0.45f) Color(0xFF1B1E28) else Color.White
        return lightColorScheme(
            primary = Color(0xFF2554D7),
            onPrimary = Color.White,
            secondary = Color(0xFFFCC737),
            onSecondary = Color(0xFF1E1E1E),
            background = fondoCustom,
            onBackground = textoSobreFondo,
            surface = Color.White,
            onSurface = Color(0xFF1B1E28),
            surfaceVariant = Color(0xFFFFF1CF),
            onSurfaceVariant = Color(0xFF3E3A2F)
        )
    }

    // 4. Temas estándar
    return when (estado.tema) {
        TemaPantalla.NORMAL -> lightColorScheme(
            primary = Color(0xFF2554D7),
            onPrimary = Color.White,
            secondary = Color(0xFFFCC737),
            onSecondary = Color(0xFF1E1E1E),
            background = Color(0xFFFFF8E8),
            onBackground = Color(0xFF1B1E28),
            surface = Color.White,
            onSurface = Color(0xFF1B1E28),
            surfaceVariant = Color(0xFFFFF1CF),
            onSurfaceVariant = Color(0xFF3E3A2F)
        )
        TemaPantalla.OSCURO -> darkColorScheme(
            primary = Color(0xFF6B8EFF),
            onPrimary = Color(0xFF0B1220),
            secondary = Color(0xFFFCC737),
            onSecondary = Color.Black,
            background = Color(0xFF1E222B),
            onBackground = Color(0xFFF3F4F6),
            surface = Color(0xFF2A2F3B),
            onSurface = Color(0xFFF3F4F6),
            surfaceVariant = Color(0xFF343A48),
            onSurfaceVariant = Color(0xFFD1D5DB)
        )
        TemaPantalla.CONTRASTE -> darkColorScheme(
            primary = Color(0xFFFFEA00),
            onPrimary = Color.Black,
            secondary = Color.White,
            onSecondary = Color.Black,
            background = Color.Black,
            onBackground = Color(0xFFFFEA00),
            surface = Color(0xFF121212),
            onSurface = Color.White,
            surfaceVariant = Color(0xFF1F1F1F),
            onSurfaceVariant = Color(0xFFFFEA00)
        )
        TemaPantalla.INVERTIDO -> darkColorScheme(
            primary = Color(0xFF7DD3FC),
            onPrimary = Color(0xFF082F49),
            secondary = Color(0xFFFDE047),
            onSecondary = Color.Black,
            background = Color(0xFF0C2336),
            onBackground = Color(0xFFE0F2FE),
            surface = Color(0xFF14324A),
            onSurface = Color(0xFFE0F2FE),
            surfaceVariant = Color(0xFF1D4361),
            onSurfaceVariant = Color(0xFFBAE6FD)
        )
    }
}