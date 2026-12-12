package cl.duoc.mpazpro.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import cl.duoc.mpazpro.ui.ajustes.AjustesEstado
import cl.duoc.mpazpro.ui.ajustes.EstiloTraje
import cl.duoc.mpazpro.ui.ajustes.FiestaChile
import cl.duoc.mpazpro.ui.ajustes.FiltroColor
import cl.duoc.mpazpro.ui.ajustes.MascotaTipo
import cl.duoc.mpazpro.ui.ajustes.TemaPantalla
import cl.duoc.mpazpro.ui.ajustes.capitalizarNombre

@Entity(tableName = "ajustes_usuario")
data class AjustesEntity(
    @PrimaryKey val id: Int = 1, // Registro único de configuración local
    val mascota: String = MascotaTipo.CUY.name,
    val nombreMascota: String = "Bruno",
    val fiestaSeleccionada: String = FiestaChile.FIESTAS_PATRIAS.name,
    val estiloTraje: String = EstiloTraje.MASCULINO.name,
    val vestirSoloEnFiesta: Boolean = true,
    val gorroPuesto: Boolean = true,
    val poleraPuesta: Boolean = true,
    val zapatosPuestos: Boolean = true,
    val lecturaVozAlta: Boolean = true,
    val comandosVoz: Boolean = true,
    val recordatorioEstudio: Boolean = false,
    val escalaTexto: Float = 1.0f,
    val tema: String = TemaPantalla.NORMAL.name,
    val filtroColor: String = FiltroColor.SIN_FILTRO.name,
    val subtitulosYSenas: Boolean = true,
    val avisosVibracionYLuz: Boolean = true,
    val colorFondoPersonalizado: Int? = null,
    val colorLenguaje: Int? = null,
    val colorMatematicas: Int? = null,
    val colorHistoria: Int? = null,
    val colorCiencias: Int? = null,
    val audioAlIngresar: Boolean = false,
    val tocaYEscucha: Boolean = false,
    val vozEstiloLoquendo: Boolean = true,
    val filtroMiopia: Boolean = false,
    val filtroAutismo: Boolean = false
) {
    fun toEstado(): AjustesEstado = AjustesEstado(
        mascota = runCatching { MascotaTipo.valueOf(mascota) }.getOrDefault(MascotaTipo.CUY),
        nombreMascota = nombreMascota.capitalizarNombre(),
        fiestaSeleccionada = runCatching { FiestaChile.valueOf(fiestaSeleccionada) }.getOrDefault(FiestaChile.FIESTAS_PATRIAS),
        estiloTraje = runCatching { EstiloTraje.valueOf(estiloTraje) }.getOrDefault(EstiloTraje.MASCULINO),
        vestirSoloEnFiesta = vestirSoloEnFiesta,
        gorroPuesto = gorroPuesto,
        poleraPuesta = poleraPuesta,
        zapatosPuestos = zapatosPuestos,
        lecturaVozAlta = lecturaVozAlta,
        comandosVoz = comandosVoz,
        recordatorioEstudio = recordatorioEstudio,
        escalaTexto = escalaTexto,
        tema = runCatching { TemaPantalla.valueOf(tema) }.getOrDefault(TemaPantalla.NORMAL),
        filtroColor = runCatching { FiltroColor.valueOf(filtroColor) }.getOrDefault(FiltroColor.SIN_FILTRO),
        subtitulosYSenas = subtitulosYSenas,
        avisosVibracionYLuz = avisosVibracionYLuz,
        colorFondoPersonalizado = colorFondoPersonalizado,
        colorLenguaje = colorLenguaje,
        colorMatematicas = colorMatematicas,
        colorHistoria = colorHistoria,
        colorCiencias = colorCiencias,
        audioAlIngresar = audioAlIngresar,
        tocaYEscucha = tocaYEscucha,
        vozEstiloLoquendo = vozEstiloLoquendo,
        filtroMiopia = filtroMiopia,
        filtroAutismo = filtroAutismo
    )

    companion object {
        fun fromEstado(estado: AjustesEstado): AjustesEntity = AjustesEntity(
            id = 1,
            mascota = estado.mascota.name,
            nombreMascota = estado.nombreMascota.capitalizarNombre(),
            fiestaSeleccionada = estado.fiestaSeleccionada.name,
            estiloTraje = estado.estiloTraje.name,
            vestirSoloEnFiesta = estado.vestirSoloEnFiesta,
            gorroPuesto = estado.gorroPuesto,
            poleraPuesta = estado.poleraPuesta,
            zapatosPuestos = estado.zapatosPuestos,
            lecturaVozAlta = estado.lecturaVozAlta,
            comandosVoz = estado.comandosVoz,
            recordatorioEstudio = estado.recordatorioEstudio,
            escalaTexto = estado.escalaTexto,
            tema = estado.tema.name,
            filtroColor = estado.filtroColor.name,
            subtitulosYSenas = estado.subtitulosYSenas,
            avisosVibracionYLuz = estado.avisosVibracionYLuz,
            colorFondoPersonalizado = estado.colorFondoPersonalizado,
            colorLenguaje = estado.colorLenguaje,
            colorMatematicas = estado.colorMatematicas,
            colorHistoria = estado.colorHistoria,
            colorCiencias = estado.colorCiencias,
            audioAlIngresar = estado.audioAlIngresar,
            tocaYEscucha = estado.tocaYEscucha,
            vozEstiloLoquendo = estado.vozEstiloLoquendo,
            filtroMiopia = estado.filtroMiopia,
            filtroAutismo = estado.filtroAutismo
        )
    }
}