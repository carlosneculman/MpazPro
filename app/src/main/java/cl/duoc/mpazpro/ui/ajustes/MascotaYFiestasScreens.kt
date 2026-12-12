package cl.duoc.mpazpro.ui.ajustes

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun MiMascotaScreen(
    ajustesRepositorio: AjustesRepositorio,
    onVolver: () -> Unit,
    onIrAFiestas: () -> Unit
) {
    val estado by ajustesRepositorio.estado.collectAsState()
    val haptic = LocalHapticFeedback.current

    var mascotaSeleccionada by remember(estado.mascota) { mutableStateOf(estado.mascota) }
    var nombreMascota by remember(estado.nombreMascota) { mutableStateOf(estado.nombreMascota) }

    fun vibrarSiActivo() {
        if (estado.avisosVibracionYLuz) {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    val nombreVacio = nombreMascota.trim().isEmpty()
    val nombreVisible = nombreMascota.capitalizarNombre()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        BarraVolverAjustes(
            titulo = "Mi mascota",
            onVolver = {
                vibrarSiActivo()
                onVolver()
            }
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(76.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surface),
                    contentAlignment = Alignment.Center
                ) {
                    MascotaChibiAvatar(
                        tipo = mascotaSeleccionada,
                        saludando = true,
                        tamano = 68.dp
                    )
                }
                Surface(
                    modifier = Modifier.weight(1f),
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface
                ) {
                    Text(
                        text = "¡Hola! ¡Soy $nombreVisible! 👋\n¡Juntos podemos lograr todo lo que nos propongamos! ✨",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface,
                        modifier = Modifier.padding(12.dp)
                    )
                }
            }
        }

        Text(
            text = "Elige a tu amigo o amiga",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        val mascotas = MascotaTipo.entries
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            mascotas.chunked(3).forEach { fila ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    fila.forEach { mascota ->
                        val elegida = mascotaSeleccionada == mascota
                        val brilloElevacion by animateDpAsState(
                            targetValue = if (elegida) 14.dp else 1.dp,
                            label = "brilloElevacion"
                        )
                        val escalaCard by animateFloatAsState(
                            targetValue = if (elegida) 1.04f else 1.0f,
                            label = "escalaMascota"
                        )
                        val colorBorde by animateColorAsState(
                            targetValue = if (elegida) MaterialTheme.colorScheme.primary else Color.LightGray.copy(alpha = 0.55f),
                            label = "bordeIluminado"
                        )
                        val fondoCard by animateColorAsState(
                            targetValue = if (elegida) Color.White else MaterialTheme.colorScheme.surface,
                            label = "fondoMascota"
                        )

                        Box(
                            modifier = Modifier
                                .weight(1f)
                                .scale(escalaCard)
                                .shadow(
                                    elevation = brilloElevacion,
                                    shape = RoundedCornerShape(18.dp),
                                    ambientColor = Color.White,
                                    spotColor = if (elegida) Color.White else Color.Black.copy(alpha = 0.15f)
                                )
                        ) {
                            Card(
                                onClick = {
                                    vibrarSiActivo()
                                    mascotaSeleccionada = mascota
                                },
                                modifier = Modifier.fillMaxWidth(),
                                shape = RoundedCornerShape(18.dp),
                                colors = CardDefaults.cardColors(containerColor = fondoCard),
                                border = BorderStroke(
                                    width = if (elegida) 2.5.dp else 1.dp,
                                    color = colorBorde
                                )
                            ) {
                                Box(modifier = Modifier.fillMaxWidth()) {
                                    Column(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(vertical = 12.dp, horizontal = 6.dp),
                                        horizontalAlignment = Alignment.CenterHorizontally
                                    ) {
                                        MascotaChibiAvatar(
                                            tipo = mascota,
                                            saludando = elegida,
                                            tamano = 58.dp
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        Text(
                                            text = mascota.etiqueta,
                                            fontSize = 13.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = if (elegida) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurface,
                                            textAlign = TextAlign.Center
                                        )
                                    }

                                    if (elegida) {
                                        Box(
                                            modifier = Modifier
                                                .align(Alignment.TopEnd)
                                                .padding(6.dp)
                                                .size(22.dp)
                                                .clip(CircleShape)
                                                .background(MaterialTheme.colorScheme.primary),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text(
                                                text = "✓",
                                                color = Color.White,
                                                fontSize = 12.sp,
                                                fontWeight = FontWeight.ExtraBold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }

                    repeat(3 - fila.size) {
                        Spacer(modifier = Modifier.weight(1f))
                    }
                }
            }
        }

        Text(
            text = "Ponle un nombre:",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        OutlinedTextField(
            value = nombreMascota,
            onValueChange = { if (it.length <= 20) nombreMascota = it },
            singleLine = true,
            isError = nombreVacio,
            placeholder = { Text("Ej: Bruno") },
            supportingText = {
                if (nombreVacio) {
                    Text("Escribe un nombre para tu mascota")
                }
            },
            shape = RoundedCornerShape(16.dp),
            modifier = Modifier.fillMaxWidth(),
            colors = OutlinedTextFieldDefaults.colors(
                focusedContainerColor = MaterialTheme.colorScheme.surface,
                unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.primary
            )
        )

        Button(
            onClick = {
                vibrarSiActivo()
                ajustesRepositorio.guardarMascota(mascotaSeleccionada, nombreVisible)
                onIrAFiestas()
            },
            enabled = !nombreVacio,
            modifier = Modifier
                .fillMaxWidth()
                .height(52.dp),
            shape = RoundedCornerShape(16.dp),
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.secondary,
                contentColor = MaterialTheme.colorScheme.onSecondary
            )
        ) {
            Text(
                text = "Vestir a $nombreVisible para las fiestas",
                fontSize = 15.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }

        Button(
            onClick = {
                vibrarSiActivo()
                ajustesRepositorio.guardarMascota(mascotaSeleccionada, nombreVisible)
                onVolver()
            },
            enabled = !nombreVacio,
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Guardar mi mascota",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

@Composable
fun FiestasChileScreen(
    ajustesRepositorio: AjustesRepositorio,
    onVolver: () -> Unit,
    onIrAPiezasTraje: () -> Unit
) {
    val estado by ajustesRepositorio.estado.collectAsState()
    val haptic = LocalHapticFeedback.current

    fun vibrarSiActivo() {
        if (estado.avisosVibracionYLuz) {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        BarraVolverAjustes(
            titulo = "Fiestas de Chile",
            onVolver = {
                vibrarSiActivo()
                onVolver()
            },
            trailing = {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(MaterialTheme.colorScheme.surfaceVariant),
                        contentAlignment = Alignment.Center
                    ) {
                        MascotaChibiCuerpoCompleto(
                            tipo = estado.mascota,
                            estilo = estado.estiloTraje,
                            gorro = true,
                            polera = true,
                            zapatos = true,
                            fiesta = estado.fiestaSeleccionada,
                            tamano = 38.dp
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = MaterialTheme.colorScheme.surface
                    ) {
                        Text(
                            text = estado.nombreMascotaFormateado,
                            fontSize = 10.sp,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.onSurface,
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 1.dp)
                        )
                    }
                }
            }
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        Text(text = estado.fiestaSeleccionada.emoji, fontSize = 18.sp)
                        Text(
                            text = estado.fiestaSeleccionada.titulo,
                            fontSize = 19.sp,
                            fontWeight = FontWeight.ExtraBold,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Traje completo: gorro, poncho o vestido y calzado.\n\nToca la fiesta que quieras.",
                        fontSize = 13.sp,
                        lineHeight = 18.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.88f)
                    )
                }

                MascotaChibiCuerpoCompleto(
                    tipo = estado.mascota,
                    estilo = estado.estiloTraje,
                    gorro = true,
                    polera = true,
                    zapatos = true,
                    fiesta = estado.fiestaSeleccionada,
                    tamano = 104.dp
                )
            }
        }

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            FiestaChile.entries.chunked(2).forEach { fila ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    fila.forEach { fiesta ->
                        val elegida = estado.fiestaSeleccionada == fiesta
                        val elevacion by animateDpAsState(
                            targetValue = if (elegida) 8.dp else 1.dp,
                            label = "fiestaElevacion"
                        )
                        Card(
                            onClick = {
                                vibrarSiActivo()
                                ajustesRepositorio.elegirFiesta(fiesta)
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(106.dp)
                                .shadow(
                                    elevation = elevacion,
                                    shape = RoundedCornerShape(18.dp),
                                    ambientColor = Color.White,
                                    spotColor = if (elegida) MaterialTheme.colorScheme.primary.copy(alpha = 0.35f) else Color.Black.copy(alpha = 0.08f)
                                ),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (elegida) {
                                    MaterialTheme.colorScheme.primary.copy(alpha = 0.10f)
                                } else {
                                    MaterialTheme.colorScheme.surface
                                }
                            ),
                            border = BorderStroke(
                                width = if (elegida) 2.dp else 1.dp,
                                color = if (elegida) MaterialTheme.colorScheme.primary else Color.LightGray.copy(alpha = 0.55f)
                            )
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(horizontal = 10.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.SpaceBetween
                                ) {
                                    Column(
                                        modifier = Modifier.weight(1f),
                                        verticalArrangement = Arrangement.Center
                                    ) {
                                        Text(
                                            text = fiesta.titulo,
                                            fontSize = 13.sp,
                                            lineHeight = 16.sp,
                                            fontWeight = FontWeight.ExtraBold,
                                            color = MaterialTheme.colorScheme.onSurface,
                                            maxLines = 2
                                        )
                                        Spacer(modifier = Modifier.height(3.dp))
                                        Text(
                                            text = fiesta.fecha,
                                            fontSize = 11.sp,
                                            lineHeight = 13.sp,
                                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f),
                                            maxLines = 2
                                        )
                                    }

                                    MascotaChibiCuerpoCompleto(
                                        tipo = estado.mascota,
                                        estilo = estado.estiloTraje,
                                        gorro = true,
                                        polera = true,
                                        zapatos = true,
                                        fiesta = fiesta,
                                        tamano = 76.dp
                                    )
                                }

                                if (elegida) {
                                    Box(
                                        modifier = Modifier
                                            .align(Alignment.TopEnd)
                                            .padding(6.dp)
                                            .size(20.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primary),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "✓",
                                            color = Color.White,
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.ExtraBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        TarjetaCheckboxAjuste(
            titulo = "Vestirlo solo cuando llegue la fiesta",
            subtitulo = "Cambia solo según el calendario",
            checked = estado.vestirSoloEnFiesta,
            onCheckedChange = {
                vibrarSiActivo()
                ajustesRepositorio.setVestirSoloEnFiesta(it)
            }
        )

        Button(
            onClick = {
                vibrarSiActivo()
                ajustesRepositorio.setPiezasTraje(gorro = true, polera = true, zapatos = true)
                onIrAPiezasTraje()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Ponerle el traje completo",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

@Composable
fun PiezasTrajeScreen(
    ajustesRepositorio: AjustesRepositorio,
    onVolver: () -> Unit,
    onGuardarYVolver: () -> Unit
) {
    val estado by ajustesRepositorio.estado.collectAsState()
    val haptic = LocalHapticFeedback.current

    var gorro by remember(estado.gorroPuesto) { mutableStateOf(estado.gorroPuesto) }
    var polera by remember(estado.poleraPuesta) { mutableStateOf(estado.poleraPuesta) }
    var zapatos by remember(estado.zapatosPuestos) { mutableStateOf(estado.zapatosPuestos) }

    fun vibrarSiActivo() {
        if (estado.avisosVibracionYLuz) {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    val estilo = estado.estiloTraje
    val detalle = detalleTrajeDe(estado.fiestaSeleccionada, estilo)
    val piezasPuestas = listOf(gorro, polera, zapatos).count { it }

    val subtituloEstado = when (piezasPuestas) {
        3 -> "Traje tradicional puesto.\nQuita o deja cada pieza como quieras."
        0 -> "Sin piezas puestas.\nToca cualquier prenda para ponérsela."
        else -> "$piezasPuestas de 3 piezas puestas.\nQuita o deja cada pieza como quieras."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        BarraVolverAjustes(
            titulo = "${estado.fiestaSeleccionada.titulo} · Vestimenta",
            onVolver = {
                vibrarSiActivo()
                onVolver()
            }
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(120.dp)
                        .clip(RoundedCornerShape(18.dp))
                        .background(MaterialTheme.colorScheme.surface),
                    contentAlignment = Alignment.Center
                ) {
                    MascotaChibiCuerpoCompleto(
                        tipo = estado.mascota,
                        estilo = estilo,
                        gorro = gorro,
                        polera = polera,
                        zapatos = zapatos,
                        fiesta = estado.fiestaSeleccionada,
                        tamano = 112.dp
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = if (piezasPuestas == 3) "Traje tradicional puesto." else "Personaliza el traje",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = subtituloEstado,
                        fontSize = 13.sp,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.85f)
                    )
                }
            }
        }

        Text(
            text = "Piezas del traje",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            EstiloTraje.entries.forEach { opcion ->
                val activo = estilo == opcion
                Surface(
                    onClick = {
                        vibrarSiActivo()
                        ajustesRepositorio.elegirEstiloTraje(opcion)
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(46.dp),
                    shape = RoundedCornerShape(14.dp),
                    color = if (activo) {
                        MaterialTheme.colorScheme.primary
                    } else {
                        MaterialTheme.colorScheme.surface
                    },
                    border = BorderStroke(
                        width = if (activo) 2.dp else 1.dp,
                        color = if (activo) MaterialTheme.colorScheme.primary else Color.LightGray
                    )
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Text(
                            text = opcion.titulo,
                            fontSize = 14.sp,
                            fontWeight = FontWeight.Bold,
                            color = if (activo) MaterialTheme.colorScheme.onPrimary else MaterialTheme.colorScheme.onSurface
                        )
                    }
                }
            }
        }

        TarjetaPiezaTraje(
            emoji = detalle.emojiGorro,
            titulo = detalle.tituloGorro,
            descripcion = detalle.descripcionGorro,
            puesto = gorro,
            onToggle = {
                vibrarSiActivo()
                gorro = it
            }
        )

        TarjetaPiezaTraje(
            emoji = detalle.emojiPrenda,
            titulo = detalle.tituloPrenda,
            descripcion = detalle.descripcionPrenda,
            puesto = polera,
            onToggle = {
                vibrarSiActivo()
                polera = it
            }
        )

        TarjetaPiezaTraje(
            emoji = detalle.emojiCalzado,
            titulo = detalle.tituloCalzado,
            descripcion = detalle.descripcionCalzado,
            puesto = zapatos,
            onToggle = {
                vibrarSiActivo()
                zapatos = it
            }
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            OutlinedButton(
                onClick = {
                    vibrarSiActivo()
                    gorro = false
                    polera = false
                    zapatos = false
                },
                modifier = Modifier
                    .weight(1f)
                    .height(46.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
            ) {
                Text(
                    text = "Quitar todo",
                    fontWeight = FontWeight.Bold
                )
            }

            OutlinedButton(
                onClick = {
                    vibrarSiActivo()
                    gorro = true
                    polera = true
                    zapatos = true
                },
                modifier = Modifier
                    .weight(1f)
                    .height(46.dp),
                shape = RoundedCornerShape(14.dp),
                border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
            ) {
                Text(
                    text = "Ponerlo todo",
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Button(
            onClick = {
                vibrarSiActivo()
                ajustesRepositorio.setPiezasTraje(gorro, polera, zapatos)
                onGuardarYVolver()
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(54.dp),
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = "Guardar cómo quedó",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold
            )
        }
    }
}

@Composable
private fun BarraVolverAjustes(
    titulo: String,
    onVolver: () -> Unit,
    trailing: (@Composable () -> Unit)? = null
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Surface(
            onClick = onVolver,
            shape = RoundedCornerShape(14.dp),
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 1.dp
        ) {
            Text(
                text = "← Volver",
                fontWeight = FontWeight.Bold,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onSurface,
                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)
            )
        }
        Text(
            text = titulo,
            fontSize = 19.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground,
            maxLines = 1,
            modifier = Modifier.weight(1f)
        )
        trailing?.invoke()
    }
}

@Composable
private fun TarjetaPiezaTraje(
    emoji: String,
    titulo: String,
    descripcion: String,
    puesto: Boolean,
    onToggle: (Boolean) -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle(!puesto) },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(46.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(MaterialTheme.colorScheme.surfaceVariant),
                contentAlignment = Alignment.Center
            ) {
                Text(text = emoji, fontSize = 26.sp)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titulo,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = descripcion,
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
            Text(
                text = if (puesto) "Puesto" else "Quitado",
                fontSize = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = if (puesto) MaterialTheme.colorScheme.primary else Color.Gray
            )
            Checkbox(
                checked = puesto,
                onCheckedChange = onToggle
            )
        }
    }
}