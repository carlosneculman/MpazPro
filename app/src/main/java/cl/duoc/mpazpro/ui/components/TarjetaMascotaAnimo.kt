package cl.duoc.mpazpro.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mpazpro.nativo.LocalLectorAccesible
import cl.duoc.mpazpro.nativo.LocalTocaYEscucha
import cl.duoc.mpazpro.nativo.LocalVozLoquendo
import cl.duoc.mpazpro.ui.ajustes.AjustesEstado
import cl.duoc.mpazpro.ui.ajustes.MascotaChibiCuerpoCompleto
import cl.duoc.mpazpro.MpazApplication

@Composable
fun TarjetaMascotaAnimo(
    ajustesEstado: AjustesEstado? = null,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val estadoActual = ajustesEstado
        ?: (context.applicationContext as MpazApplication).ajustesRepositorio.estado.collectAsState().value

    val lector = LocalLectorAccesible.current
    val tocaYEscucha = LocalTocaYEscucha.current
    val vozLoquendo = LocalVozLoquendo.current

    val frases = remember {
        listOf(
            "¡Lo haces bien!",
            "¡Eres genial!",
            "¡No te rindas!",
            "¡Ídolo!"
        )
    }
    var indiceFrase by rememberSaveable { mutableIntStateOf(0) }
    val fraseActual = frases[indiceFrase]
    val nombreVisible = estadoActual.nombreMascotaFormateado

    Card(
        modifier = modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable {
                indiceFrase = (indiceFrase + 1) % frases.size
                if (tocaYEscucha) {
                    lector?.hablar("$nombreVisible dice: ${frases[indiceFrase]}", vozLoquendo)
                }
            },
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            MascotaChibiCuerpoCompleto(
                tipo = estadoActual.mascota,
                estilo = estadoActual.estiloTraje,
                gorro = estadoActual.gorroPuesto,
                polera = estadoActual.poleraPuesta,
                zapatos = estadoActual.zapatosPuestos,
                fiesta = estadoActual.fiestaSeleccionada,
                tamano = 64.dp
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = nombreVisible,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f)
                )
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = MaterialTheme.colorScheme.primary.copy(alpha = 0.12f),
                    modifier = Modifier.padding(top = 4.dp)
                ) {
                    Text(
                        text = fraseActual,
                        fontSize = 16.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                    )
                }
            }
            Text(
                text = "Tócame",
                fontSize = 11.sp,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
            )
        }
    }
}