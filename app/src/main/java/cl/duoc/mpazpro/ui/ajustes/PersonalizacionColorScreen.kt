package cl.duoc.mpazpro.ui.ajustes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mpazpro.domain.Materia
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.hypot
import kotlin.math.sin

private data class ColorRapido(
    val nombre: String,
    val muestra: Color,
    val paraFondo: Color,
    val paraMateria: Color
)

private val COLORES_RAPIDOS = listOf(
    ColorRapido("Rojo", Color(0xFFE53935), Color(0xFFFFCDD2), Color(0xFFC62828)),
    ColorRapido("Azul", Color(0xFF1E88E5), Color(0xFFBBDEFB), Color(0xFF0056B3)),
    ColorRapido("Verde", Color(0xFF43A047), Color(0xFFC8E6C9), Color(0xFF2E7D32)),
    ColorRapido("Amarillo", Color(0xFFFDD835), Color(0xFFFFF9C4), Color(0xFFF5BE17)),
    ColorRapido("Naranja", Color(0xFFFB8C00), Color(0xFFFFE0B2), Color(0xFFE65100))
)

@Composable
fun PersonalizacionColorScreen(
    ajustesRepositorio: AjustesRepositorio,
    onVolver: () -> Unit
) {
    val estado by ajustesRepositorio.estado.collectAsState()
    val haptic = LocalHapticFeedback.current

    fun vibrarSiActivo() {
        if (estado.avisosVibracionYLuz) {
            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
        }
    }

    var colorFondoDraft by remember(estado.colorFondoPersonalizado) {
        mutableStateOf(
            estado.colorFondoPersonalizado?.let { Color(it) } ?: Color(0xFFFFF8E8)
        )
    }
    var avisoFondoAplicado by remember { mutableStateOf(false) }

    var materiaSeleccionada by remember { mutableStateOf(Materia.LENGUAJE) }
    var colorMateriaDraft by remember(
        materiaSeleccionada,
        estado.colorLenguaje,
        estado.colorMatematicas,
        estado.colorHistoria,
        estado.colorCiencias
    ) {
        mutableStateOf(
            estado.colorPersonalizadoDe(materiaSeleccionada)
                ?: materiaSeleccionada.colores().principal
        )
    }
    var avisoMateriaAplicada by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // Barra superior
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Surface(
                onClick = {
                    vibrarSiActivo()
                    onVolver()
                },
                shape = RoundedCornerShape(14.dp),
                color = MaterialTheme.colorScheme.surface,
                shadowElevation = 1.dp
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    Icon(
                        Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Volver",
                        modifier = Modifier.size(18.dp),
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                    Text(
                        text = "Volver",
                        fontWeight = FontWeight.Bold,
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
            Text(
                text = "Personalización de color",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground,
                maxLines = 1
            )
        }

        // SECCIÓN 1: PALETA DE COLOR PARA EL FONDO
        Text(
            text = "Paleta de color para el fondo",
            fontSize = 16.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    RuedaDeColor(
                        colorActual = colorFondoDraft,
                        tamano = 148.dp,
                        onColorChange = {
                            colorFondoDraft = it
                            avisoFondoAplicado = false
                        }
                    )

                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = "Desliza o toca el círculo para elegir el color de fondo",
                            fontSize = 13.sp,
                            lineHeight = 18.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.78f)
                        )
                        // Vista previa del fondo elegido
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(46.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(colorFondoDraft)
                                .border(
                                    1.5.dp,
                                    Color.Gray.copy(alpha = 0.35f),
                                    RoundedCornerShape(14.dp)
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Vista previa",
                                fontSize = 13.sp,
                                fontWeight = FontWeight.Bold,
                                color = if (colorFondoDraft.luminance() > 0.45f) Color(0xFF1B1E28) else Color.White
                            )
                        }
                    }
                }

                FilaColoresRapidos(
                    seleccionado = colorFondoDraft,
                    usarColorDeFondo = true,
                    onElegir = { rapido ->
                        vibrarSiActivo()
                        colorFondoDraft = rapido.paraFondo
                        avisoFondoAplicado = false
                    }
                )

                Button(
                    onClick = {
                        vibrarSiActivo()
                        ajustesRepositorio.guardarColorFondo(colorFondoDraft)
                        avisoFondoAplicado = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (avisoFondoAplicado) "✓ Fondo aplicado" else "Aplicar al fondo",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        // SECCIÓN 2: COLOR PARA LAS MATERIAS
        Text(
            text = "Color para las materias",
            fontSize = 16.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
            Materia.entries.chunked(2).forEach { fila ->
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    fila.forEach { materia ->
                        val elegida = materiaSeleccionada == materia
                        val colorCard = if (elegida) {
                            colorMateriaDraft
                        } else {
                            estado.colorPersonalizadoDe(materia) ?: materia.colores().principal
                        }
                        val colorTexto = if (colorCard.luminance() > 0.62f) Color(0xFF1B1E28) else Color.White

                        Card(
                            onClick = {
                                vibrarSiActivo()
                                materiaSeleccionada = materia
                                avisoMateriaAplicada = false
                            },
                            modifier = Modifier
                                .weight(1f)
                                .height(84.dp),
                            shape = RoundedCornerShape(18.dp),
                            colors = CardDefaults.cardColors(containerColor = colorCard),
                            border = if (elegida) {
                                BorderStroke(3.dp, MaterialTheme.colorScheme.onBackground)
                            } else {
                                null
                            }
                        ) {
                            Box(modifier = Modifier.fillMaxSize()) {
                                Row(
                                    modifier = Modifier
                                        .fillMaxSize()
                                        .padding(horizontal = 12.dp, vertical = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .size(36.dp)
                                            .clip(CircleShape)
                                            .background(colorTexto.copy(alpha = 0.22f)),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Icon(
                                            imageVector = materia.icono(),
                                            contentDescription = null,
                                            tint = colorTexto,
                                            modifier = Modifier.size(20.dp)
                                        )
                                    }
                                    Text(
                                        text = materia.titulo,
                                        fontSize = 13.sp,
                                        lineHeight = 16.sp,
                                        fontWeight = FontWeight.ExtraBold,
                                        color = colorTexto,
                                        maxLines = 2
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
                                        Icon(
                                            Icons.Default.Check,
                                            contentDescription = null,
                                            tint = Color.White,
                                            modifier = Modifier.size(13.dp)
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        // Panel de ajuste para la materia seleccionada
        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(22.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                Text(
                    text = "Ajustar color de: ${materiaSeleccionada.titulo}",
                    fontSize = 15.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Column(
                        modifier = Modifier.weight(1f),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        BarraArcoirisColor(
                            colorActual = colorMateriaDraft,
                            onColorChange = {
                                colorMateriaDraft = it
                                avisoMateriaAplicada = false
                            }
                        )
                        Text(
                            text = "Desliza para cambiar color",
                            fontSize = 12.sp,
                            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                        )
                    }

                    // Tarjeta miniatura en vivo ("se cambia de color")
                    val textoPreview = if (colorMateriaDraft.luminance() > 0.62f) Color(0xFF1B1E28) else Color.White
                    Column(
                        modifier = Modifier
                            .width(96.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .background(colorMateriaDraft)
                            .padding(vertical = 12.dp, horizontal = 8.dp),
                        horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Icon(
                            imageVector = materiaSeleccionada.icono(),
                            contentDescription = null,
                            tint = textoPreview,
                            modifier = Modifier.size(24.dp)
                        )
                        Text(
                            text = materiaSeleccionada.titulo,
                            fontSize = 11.sp,
                            lineHeight = 13.sp,
                            fontWeight = FontWeight.Bold,
                            color = textoPreview,
                            textAlign = TextAlign.Center,
                            maxLines = 2
                        )
                    }
                }

                FilaColoresRapidos(
                    seleccionado = colorMateriaDraft,
                    usarColorDeFondo = false,
                    onElegir = { rapido ->
                        vibrarSiActivo()
                        colorMateriaDraft = rapido.paraMateria
                        avisoMateriaAplicada = false
                    }
                )

                Button(
                    onClick = {
                        vibrarSiActivo()
                        ajustesRepositorio.guardarColorMateria(materiaSeleccionada, colorMateriaDraft)
                        avisoMateriaAplicada = true
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (avisoMateriaAplicada) "✓ Color aplicado a ${materiaSeleccionada.titulo}" else "Aplicar color",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.ExtraBold
                    )
                }
            }
        }

        // Botón para restaurar colores originales
        OutlinedButton(
            onClick = {
                vibrarSiActivo()
                ajustesRepositorio.restablecerColores()
                colorFondoDraft = Color(0xFFFFF8E8)
                colorMateriaDraft = materiaSeleccionada.colores().principal
                avisoFondoAplicado = false
                avisoMateriaAplicada = false
            },
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp),
            shape = RoundedCornerShape(14.dp),
            border = BorderStroke(1.5.dp, MaterialTheme.colorScheme.primary)
        ) {
            Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "Restablecer colores originales",
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(12.dp))
    }
}

@Composable
private fun RuedaDeColor(
    colorActual: Color,
    tamano: Dp,
    onColorChange: (Color) -> Unit
) {
    val callbackActual by rememberUpdatedState(onColorChange)

    val hsvInicial = remember(colorActual) {
        FloatArray(3).also { android.graphics.Color.colorToHSV(colorActual.toArgb(), it) }
    }
    val hue = hsvInicial[0]
    val sat = hsvInicial[1]

    fun calcularColorDesdeOffset(posicion: Offset, size: IntSize) {
        val cx = size.width / 2f
        val cy = size.height / 2f
        val radio = minOf(cx, cy).coerceAtLeast(1f)
        val dx = posicion.x - cx
        val dy = posicion.y - cy
        val angulo = ((Math.toDegrees(atan2(dy.toDouble(), dx.toDouble())).toFloat()) + 360f) % 360f
        val saturacion = (hypot(dx, dy) / radio).coerceIn(0f, 1f)
        callbackActual(Color.hsv(hue = angulo, saturation = saturacion, value = 1f))
    }

    Canvas(
        modifier = Modifier
            .size(tamano)
            .pointerInput(Unit) {
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    calcularColorDesdeOffset(down.position, size)
                    down.consume()
                    val pointerId = down.id
                    while (true) {
                        val event = awaitPointerEvent()
                        val change = event.changes.firstOrNull { it.id == pointerId } ?: break
                        if (!change.pressed) break
                        calcularColorDesdeOffset(change.position, size)
                        change.consume()
                    }
                }
            }
    ) {
        val radio = size.minDimension / 2f
        val centro = Offset(size.width / 2f, size.height / 2f)

        drawCircle(
            brush = Brush.sweepGradient(
                colors = listOf(
                    Color.Red,
                    Color.Yellow,
                    Color.Green,
                    Color.Cyan,
                    Color.Blue,
                    Color.Magenta,
                    Color.Red
                ),
                center = centro
            ),
            radius = radio,
            center = centro
        )
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(Color.White, Color.Transparent),
                center = centro,
                radius = radio
            ),
            radius = radio,
            center = centro
        )
        drawCircle(
            color = Color.Black.copy(alpha = 0.12f),
            radius = radio,
            center = centro,
            style = Stroke(width = 3f)
        )

        val rad = Math.toRadians(hue.toDouble())
        val selectorX = centro.x + (cos(rad) * radio * sat).toFloat()
        val selectorY = centro.y + (sin(rad) * radio * sat).toFloat()
        val punto = Offset(selectorX, selectorY)

        drawCircle(color = Color.White, radius = 14f, center = punto)
        drawCircle(color = colorActual, radius = 9f, center = punto)
        drawCircle(color = Color(0xFF1B1E28), radius = 14f, center = punto, style = Stroke(width = 3f))
    }
}

@Composable
private fun BarraArcoirisColor(
    colorActual: Color,
    onColorChange: (Color) -> Unit
) {
    val callbackActual by rememberUpdatedState(onColorChange)

    val hsv = remember(colorActual) {
        FloatArray(3).also { android.graphics.Color.colorToHSV(colorActual.toArgb(), it) }
    }
    val fraccionHue = (hsv[0] / 360f).coerceIn(0f, 1f)

    fun calcularColorEnX(x: Float, width: Int) {
        val fraccion = (x / width.coerceAtLeast(1)).coerceIn(0f, 1f)
        val hue = (fraccion * 360f).coerceIn(0f, 359.9f)
        callbackActual(Color.hsv(hue = hue, saturation = 0.84f, value = 0.78f))
    }

    Canvas(
        modifier = Modifier
            .fillMaxWidth()
            .height(28.dp)
            .pointerInput(Unit) {
                awaitEachGesture {
                    val down = awaitFirstDown(requireUnconsumed = false)
                    calcularColorEnX(down.position.x, size.width)
                    down.consume()
                    val pointerId = down.id
                    while (true) {
                        val event = awaitPointerEvent()
                        val change = event.changes.firstOrNull { it.id == pointerId } ?: break
                        if (!change.pressed) break
                        calcularColorEnX(change.position.x, size.width)
                        change.consume()
                    }
                }
            }
    ) {
        val barraAltura = size.height * 0.56f
        val topY = (size.height - barraAltura) / 2f

        drawRoundRect(
            brush = Brush.horizontalGradient(
                colors = listOf(
                    Color.Red,
                    Color.Yellow,
                    Color.Green,
                    Color.Cyan,
                    Color.Blue,
                    Color.Magenta,
                    Color.Red
                )
            ),
            topLeft = Offset(0f, topY),
            size = androidx.compose.ui.geometry.Size(size.width, barraAltura),
            cornerRadius = CornerRadius(barraAltura / 2f, barraAltura / 2f)
        )

        val xSelector = (fraccionHue * size.width).coerceIn(14f, (size.width - 14f).coerceAtLeast(14f))
        val centroSelector = Offset(xSelector, size.height / 2f)

        drawCircle(color = Color.White, radius = 15f, center = centroSelector)
        drawCircle(color = colorActual, radius = 10f, center = centroSelector)
        drawCircle(color = Color(0xFF1B1E28), radius = 15f, center = centroSelector, style = Stroke(width = 3f))
    }
}

@Composable
private fun FilaColoresRapidos(
    seleccionado: Color,
    usarColorDeFondo: Boolean,
    onElegir: (ColorRapido) -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        COLORES_RAPIDOS.forEach { rapido ->
            val objetivo = if (usarColorDeFondo) rapido.paraFondo else rapido.paraMateria
            val activo = seleccionado.toArgb() == objetivo.toArgb()
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                modifier = Modifier
                    .clip(RoundedCornerShape(10.dp))
                    .clickable { onElegir(rapido) }
                    .padding(horizontal = 4.dp, vertical = 2.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(rapido.muestra)
                        .border(
                            width = if (activo) 3.dp else 1.dp,
                            color = if (activo) MaterialTheme.colorScheme.primary else Color.Black.copy(alpha = 0.15f),
                            shape = CircleShape
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    if (activo) {
                        Icon(
                            Icons.Default.Check,
                            contentDescription = null,
                            tint = if (rapido.muestra.luminance() > 0.6f) Color.Black else Color.White,
                            modifier = Modifier.size(18.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = rapido.nombre,
                    fontSize = 11.sp,
                    fontWeight = if (activo) FontWeight.Bold else FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
            }
        }
    }
}