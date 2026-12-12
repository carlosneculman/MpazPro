package cl.duoc.mpazpro.nativo

import android.content.Context
import android.speech.tts.TextToSpeech
import androidx.compose.runtime.staticCompositionLocalOf
import java.util.Locale

class LectorAccesible(context: Context) : TextToSpeech.OnInitListener {

    private var tts: TextToSpeech? = TextToSpeech(context.applicationContext, this)
    private var listo = false
    private var textoPendiente: String? = null
    private var estiloPendiente: Boolean = true

    override fun onInit(status: Int) {
        if (status == TextToSpeech.SUCCESS) {
            val esChile = Locale("es", "CL")
            val res = tts?.setLanguage(esChile)
            if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                tts?.setLanguage(Locale("es", "ES"))
            }
            listo = true
            textoPendiente?.let {
                hablar(it, estiloPendiente)
                textoPendiente = null
            }
        }
    }

    fun hablar(texto: String, estiloLoquendo: Boolean = true) {
        if (texto.isBlank()) return
        if (!listo) {
            textoPendiente = texto
            estiloPendiente = estiloLoquendo
            return
        }
        if (estiloLoquendo) {
            tts?.setPitch(0.80f)
            tts?.setSpeechRate(1.06f)
        } else {
            tts?.setPitch(1.0f)
            tts?.setSpeechRate(0.95f)
        }
        tts?.speak(texto, TextToSpeech.QUEUE_FLUSH, null, "mpaz_tts_${System.currentTimeMillis()}")
    }

    fun detener() {
        tts?.stop()
    }

    fun liberar() {
        tts?.stop()
        tts?.shutdown()
        tts = null
        listo = false
    }
}

val LocalLectorAccesible = staticCompositionLocalOf<LectorAccesible?> { null }
val LocalTocaYEscucha = staticCompositionLocalOf { false }
val LocalVozLoquendo = staticCompositionLocalOf { true }
val LocalFiltroMiopia = staticCompositionLocalOf { false }