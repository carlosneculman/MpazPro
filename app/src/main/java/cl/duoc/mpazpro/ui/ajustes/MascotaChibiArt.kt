package cl.duoc.mpazpro.ui.ajustes

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

private data class PaletaChibi(
    val cuerpo: Color,
    val secundario: Color,
    val acento: Color,
    val orejaInterna: Color,
    val linea: Color = Color(0xFF3E2723)
)

private fun paletaDe(tipo: MascotaTipo): PaletaChibi = when (tipo) {
    MascotaTipo.GATO -> PaletaChibi(
        cuerpo = Color(0xFFB0BEC5),
        secundario = Color(0xFFF5F7FA),
        acento = Color(0xFF78909C),
        orejaInterna = Color(0xFFF8BBD0)
    )
    MascotaTipo.PERRO -> PaletaChibi(
        cuerpo = Color(0xFFE0AE6F),
        secundario = Color(0xFFFFF4E0),
        acento = Color(0xFF8D5524),
        orejaInterna = Color(0xFF794821)
    )
    MascotaTipo.HAMSTER -> PaletaChibi(
        cuerpo = Color(0xFFF6C27D),
        secundario = Color(0xFFFFF9EC),
        acento = Color(0xFFE09145),
        orejaInterna = Color(0xFFF48FB1)
    )
    MascotaTipo.CUY -> PaletaChibi(
        cuerpo = Color(0xFFFFF3E0),
        secundario = Color(0xFFD9823B),
        acento = Color(0xFF5D4037),
        orejaInterna = Color(0xFFF48FB1)
    )
    MascotaTipo.LORO -> PaletaChibi(
        cuerpo = Color(0xFF4CAF50),
        secundario = Color(0xFFFFEB3B),
        acento = Color(0xFF1E88E5),
        orejaInterna = Color(0xFFE53935)
    )
}

@Composable
fun MascotaChibiAvatar(
    tipo: MascotaTipo,
    saludando: Boolean = false,
    tamano: Dp = 64.dp,
    modifier: Modifier = Modifier
) {
    val paleta = paletaDe(tipo)
    Canvas(modifier = modifier.size(tamano)) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val radioCabeza = w * 0.31f
        val cyCabeza = h * 0.45f
        val trazo = w * 0.026f

        // Torso
        drawOval(
            color = paleta.cuerpo,
            topLeft = Offset(cx - w * 0.25f, h * 0.67f),
            size = Size(w * 0.50f, h * 0.31f)
        )
        drawOval(
            color = paleta.linea,
            topLeft = Offset(cx - w * 0.25f, h * 0.67f),
            size = Size(w * 0.50f, h * 0.31f),
            style = Stroke(width = trazo)
        )
        drawOval(
            color = paleta.secundario,
            topLeft = Offset(cx - w * 0.14f, h * 0.72f),
            size = Size(w * 0.28f, h * 0.22f)
        )

        // Alas del loro o patita saludando
        if (tipo == MascotaTipo.LORO) {
            drawOval(
                color = paleta.acento,
                topLeft = Offset(cx - w * 0.33f, h * 0.68f),
                size = Size(w * 0.14f, h * 0.22f)
            )
            drawOval(
                color = paleta.acento,
                topLeft = Offset(cx + w * 0.19f, if (saludando) h * 0.54f else h * 0.68f),
                size = Size(w * 0.15f, h * 0.20f)
            )
            drawOval(
                color = paleta.linea,
                topLeft = Offset(cx + w * 0.19f, if (saludando) h * 0.54f else h * 0.68f),
                size = Size(w * 0.15f, h * 0.20f),
                style = Stroke(width = trazo)
            )
        } else if (saludando) {
            drawOval(
                color = paleta.cuerpo,
                topLeft = Offset(cx + w * 0.22f, h * 0.57f),
                size = Size(w * 0.16f, h * 0.13f)
            )
            drawOval(
                color = paleta.linea,
                topLeft = Offset(cx + w * 0.22f, h * 0.57f),
                size = Size(w * 0.16f, h * 0.13f),
                style = Stroke(width = trazo)
            )
        }

        // Semillita del hámster en las patitas
        if (tipo == MascotaTipo.HAMSTER) {
            drawOval(
                color = Color(0xFF5D4037),
                topLeft = Offset(cx - w * 0.055f, h * 0.78f),
                size = Size(w * 0.11f, h * 0.14f)
            )
            drawLine(
                color = Color(0xFFFFF8E1),
                start = Offset(cx, h * 0.80f),
                end = Offset(cx, h * 0.90f),
                strokeWidth = w * 0.02f,
                cap = StrokeCap.Round
            )
        }

        dibujarCabezaChibi(tipo, paleta, cx, cyCabeza, radioCabeza)
    }
}

@Composable
fun MascotaChibiCuerpoCompleto(
    tipo: MascotaTipo,
    estilo: EstiloTraje,
    gorro: Boolean,
    polera: Boolean,
    zapatos: Boolean,
    fiesta: FiestaChile = FiestaChile.FIESTAS_PATRIAS,
    tamano: Dp = 112.dp,
    modifier: Modifier = Modifier
) {
    val paleta = paletaDe(tipo)
    Canvas(modifier = modifier.size(tamano)) {
        val w = size.width
        val h = size.height
        val cx = w / 2f
        val radioCabeza = w * 0.245f
        val cyCabeza = h * 0.375f
        val trazo = w * 0.022f

        // Sombra suave en el suelo
        drawOval(
            color = Color.Black.copy(alpha = 0.10f),
            topLeft = Offset(cx - w * 0.26f, h * 0.895f),
            size = Size(w * 0.52f, h * 0.065f)
        )

        // Cola o plumas traseras según especie
        dibujarColaTrasera(tipo, paleta, cx, w, h, trazo)

        // Calzado o patitas
        dibujarCalzadoFiesta(fiesta, estilo, zapatos, paleta, cx, w, h, trazo)

        // Cuerpo base
        drawOval(
            color = paleta.cuerpo,
            topLeft = Offset(cx - w * 0.21f, h * 0.53f),
            size = Size(w * 0.42f, h * 0.31f)
        )
        drawOval(
            color = paleta.linea,
            topLeft = Offset(cx - w * 0.21f, h * 0.53f),
            size = Size(w * 0.42f, h * 0.31f),
            style = Stroke(width = trazo)
        )
        drawOval(
            color = paleta.secundario,
            topLeft = Offset(cx - w * 0.12f, h * 0.58f),
            size = Size(w * 0.24f, h * 0.21f)
        )

        // Bracitos o alas
        val colorBrazo = if (tipo == MascotaTipo.LORO) paleta.acento else paleta.cuerpo
        drawOval(
            color = colorBrazo,
            topLeft = Offset(cx - w * 0.29f, h * 0.57f),
            size = Size(w * 0.13f, h * 0.14f)
        )
        drawOval(
            color = paleta.linea,
            topLeft = Offset(cx - w * 0.29f, h * 0.57f),
            size = Size(w * 0.13f, h * 0.14f),
            style = Stroke(width = trazo)
        )
        drawOval(
            color = colorBrazo,
            topLeft = Offset(cx + w * 0.16f, h * 0.57f),
            size = Size(w * 0.13f, h * 0.14f)
        )
        drawOval(
            color = paleta.linea,
            topLeft = Offset(cx + w * 0.16f, h * 0.57f),
            size = Size(w * 0.13f, h * 0.14f),
            style = Stroke(width = trazo)
        )

        // Vestimenta principal según fiesta y género
        if (polera) {
            dibujarTrajeFiesta(fiesta, estilo, cx, w, h, trazo)
        }

        // Cabeza chibi
        dibujarCabezaChibi(tipo, paleta, cx, cyCabeza, radioCabeza)

        // Gorro / tocado según fiesta y género
        if (gorro) {
            dibujarGorroFiesta(fiesta, estilo, cx, cyCabeza, radioCabeza, w, h, trazo)
        }
    }
}

private fun DrawScope.dibujarColaTrasera(
    tipo: MascotaTipo,
    paleta: PaletaChibi,
    cx: Float,
    w: Float,
    h: Float,
    trazo: Float
) {
    when (tipo) {
        MascotaTipo.GATO -> {
            val cola = Path().apply {
                moveTo(cx + w * 0.16f, h * 0.76f)
                cubicTo(cx + w * 0.34f, h * 0.76f, cx + w * 0.36f, h * 0.58f, cx + w * 0.28f, h * 0.55f)
            }
            drawPath(cola, paleta.acento, style = Stroke(width = w * 0.065f, cap = StrokeCap.Round))
        }
        MascotaTipo.PERRO -> {
            val cola = Path().apply {
                moveTo(cx + w * 0.17f, h * 0.74f)
                quadraticTo(cx + w * 0.30f, h * 0.68f, cx + w * 0.28f, h * 0.60f)
            }
            drawPath(cola, paleta.acento, style = Stroke(width = w * 0.06f, cap = StrokeCap.Round))
        }
        MascotaTipo.LORO -> {
            // Plumas de cola roja, amarilla y azul atrás
            drawOval(
                color = Color(0xFFE53935),
                topLeft = Offset(cx + w * 0.14f, h * 0.72f),
                size = Size(w * 0.16f, h * 0.12f)
            )
            drawOval(
                color = Color(0xFF1E88E5),
                topLeft = Offset(cx + w * 0.18f, h * 0.76f),
                size = Size(w * 0.15f, h * 0.10f)
            )
            drawOval(
                color = paleta.linea,
                topLeft = Offset(cx + w * 0.14f, h * 0.72f),
                size = Size(w * 0.16f, h * 0.12f),
                style = Stroke(width = trazo * 0.8f)
            )
        }
        else -> Unit
    }
}

private fun DrawScope.dibujarCalzadoFiesta(
    fiesta: FiestaChile,
    estilo: EstiloTraje,
    zapatos: Boolean,
    paleta: PaletaChibi,
    cx: Float,
    w: Float,
    h: Float,
    trazo: Float
) {
    val masc = estilo == EstiloTraje.MASCULINO
    val colorCalzado = if (!zapatos) {
        if (paleta.cuerpo == Color(0xFFFFF3E0)) Color(0xFFF48FB1) else paleta.cuerpo
    } else when (fiesta) {
        FiestaChile.FIESTAS_PATRIAS -> if (masc) Color(0xFF6D4C41) else Color(0xFF263238)
        FiestaChile.LA_TIRANA -> if (masc) Color(0xFFC62828) else Color(0xFFD81B60)
        FiestaChile.TAPATI_RAPA_NUI -> Color(0xFFD7A86E)
        FiestaChile.WE_TRIPANTU -> Color(0xFF2E2E34)
        FiestaChile.CUASIMODO -> if (masc) Color(0xFF5D4037) else Color(0xFFE0E0E0)
        FiestaChile.CHILOE -> Color(0xFF795548)
    }

    drawRoundRect(
        color = colorCalzado,
        topLeft = Offset(cx - w * 0.17f, h * 0.79f),
        size = Size(w * 0.135f, h * 0.13f),
        cornerRadius = CornerRadius(w * 0.055f, w * 0.055f)
    )
    drawRoundRect(
        color = colorCalzado,
        topLeft = Offset(cx + w * 0.035f, h * 0.79f),
        size = Size(w * 0.135f, h * 0.13f),
        cornerRadius = CornerRadius(w * 0.055f, w * 0.055f)
    )
    drawRoundRect(
        color = paleta.linea,
        topLeft = Offset(cx - w * 0.17f, h * 0.79f),
        size = Size(w * 0.135f, h * 0.13f),
        cornerRadius = CornerRadius(w * 0.055f, w * 0.055f),
        style = Stroke(width = trazo)
    )
    drawRoundRect(
        color = paleta.linea,
        topLeft = Offset(cx + w * 0.035f, h * 0.79f),
        size = Size(w * 0.135f, h * 0.13f),
        cornerRadius = CornerRadius(w * 0.055f, w * 0.055f),
        style = Stroke(width = trazo)
    )

    if (zapatos) {
        val colorDetalle = when (fiesta) {
            FiestaChile.LA_TIRANA -> Color(0xFFFFD54F)
            FiestaChile.TAPATI_RAPA_NUI -> Color(0xFFE91E63)
            FiestaChile.CHILOE -> Color(0xFFEFDFC8)
            else -> Color(0xFF3E2723)
        }
        drawRect(
            color = colorDetalle,
            topLeft = Offset(cx - w * 0.165f, h * 0.82f),
            size = Size(w * 0.125f, h * 0.03f)
        )
        drawRect(
            color = colorDetalle,
            topLeft = Offset(cx + w * 0.04f, h * 0.82f),
            size = Size(w * 0.125f, h * 0.03f)
        )
    }
}

private fun DrawScope.dibujarTrajeFiesta(
    fiesta: FiestaChile,
    estilo: EstiloTraje,
    cx: Float,
    w: Float,
    h: Float,
    trazo: Float
) {
    val masc = estilo == EstiloTraje.MASCULINO
    val linea = Color(0xFF3E2723)

    when (fiesta) {
        FiestaChile.FIESTAS_PATRIAS -> {
            if (masc) {
                // Chamanto tricolor + banderita chilena
                val poncho = Path().apply {
                    moveTo(cx - w * 0.19f, h * 0.56f)
                    lineTo(cx + w * 0.19f, h * 0.56f)
                    lineTo(cx + w * 0.25f, h * 0.79f)
                    lineTo(cx, h * 0.84f)
                    lineTo(cx - w * 0.25f, h * 0.79f)
                    close()
                }
                drawPath(poncho, Color(0xFFC62828))
                drawLine(Color(0xFF1565C0), Offset(cx - w * 0.21f, h * 0.67f), Offset(cx + w * 0.21f, h * 0.67f), h * 0.05f)
                drawLine(Color.White, Offset(cx - w * 0.22f, h * 0.74f), Offset(cx + w * 0.22f, h * 0.74f), h * 0.03f)
                drawPath(poncho, linea, style = Stroke(width = trazo, join = StrokeJoin.Round))

                // Banderita chilena a la izquierda
                drawLine(Color(0xFF6D4C41), Offset(cx - w * 0.30f, h * 0.44f), Offset(cx - w * 0.26f, h * 0.68f), w * 0.025f, StrokeCap.Round)
                drawRect(Color.White, Offset(cx - w * 0.44f, h * 0.45f), Size(w * 0.15f, h * 0.06f))
                drawRect(Color(0xFFD32F2F), Offset(cx - w * 0.44f, h * 0.51f), Size(w * 0.15f, h * 0.06f))
                drawRect(Color(0xFF1565C0), Offset(cx - w * 0.44f, h * 0.45f), Size(w * 0.065f, h * 0.06f))
                drawCircle(Color.White, w * 0.014f, Offset(cx - w * 0.408f, h * 0.48f))
            } else {
                // Vestido de china floreado + delantal blanco
                val vestido = Path().apply {
                    moveTo(cx - w * 0.16f, h * 0.56f)
                    lineTo(cx + w * 0.16f, h * 0.56f)
                    lineTo(cx + w * 0.29f, h * 0.83f)
                    lineTo(cx - w * 0.29f, h * 0.83f)
                    close()
                }
                drawPath(vestido, Color(0xFFD81B60))
                drawPath(vestido, linea, style = Stroke(width = trazo, join = StrokeJoin.Round))
                drawRoundRect(Color.White, Offset(cx - w * 0.12f, h * 0.64f), Size(w * 0.24f, h * 0.17f), CornerRadius(10f, 10f))
                drawCircle(Color(0xFFFFEB3B), w * 0.028f, Offset(cx - w * 0.18f, h * 0.74f))
                drawCircle(Color(0xFFFFEB3B), w * 0.028f, Offset(cx + w * 0.18f, h * 0.74f))
                // Pañuelo blanco en mano
                val panuelo = Path().apply {
                    moveTo(cx - w * 0.27f, h * 0.58f)
                    lineTo(cx - w * 0.41f, h * 0.52f)
                    lineTo(cx - w * 0.36f, h * 0.67f)
                    close()
                }
                drawPath(panuelo, Color.White)
                drawPath(panuelo, linea, style = Stroke(width = trazo * 0.8f))
            }
        }

        FiestaChile.LA_TIRANA -> {
            // Capa roja brillante atrás + traje nortino turquesa y dorado
            val capa = Path().apply {
                moveTo(cx - w * 0.21f, h * 0.56f)
                lineTo(cx + w * 0.21f, h * 0.56f)
                lineTo(cx + w * 0.33f, h * 0.82f)
                lineTo(cx - w * 0.33f, h * 0.82f)
                close()
            }
            drawPath(capa, if (masc) Color(0xFFD32F2F) else Color(0xFFE91E63))
            drawPath(capa, linea, style = Stroke(width = trazo, join = StrokeJoin.Round))

            // Pechera turquesa bordada en oro
            val pechera = Path().apply {
                moveTo(cx - w * 0.16f, h * 0.56f)
                lineTo(cx + w * 0.16f, h * 0.56f)
                lineTo(cx + w * 0.20f, h * 0.80f)
                lineTo(cx, h * 0.85f)
                lineTo(cx - w * 0.20f, h * 0.80f)
                close()
            }
            drawPath(pechera, Color(0xFF00ACC1))
            drawPath(pechera, Color(0xFFFFCA28), style = Stroke(width = w * 0.028f, join = StrokeJoin.Round))
            // Detalles dorados y fucsia
            drawCircle(Color(0xFFFFD54F), w * 0.042f, Offset(cx, h * 0.67f))
            drawCircle(Color(0xFFE91E63), w * 0.022f, Offset(cx, h * 0.67f))
            drawLine(Color(0xFFFFD54F), Offset(cx - w * 0.15f, h * 0.76f), Offset(cx + w * 0.15f, h * 0.76f), h * 0.03f)
        }

        FiestaChile.TAPATI_RAPA_NUI -> {
            // Falda polinésica de fibras naturales y plumas
            val falda = Path().apply {
                moveTo(cx - w * 0.18f, h * 0.66f)
                lineTo(cx + w * 0.18f, h * 0.66f)
                lineTo(cx + w * 0.26f, h * 0.83f)
                lineTo(cx - w * 0.26f, h * 0.83f)
                close()
            }
            drawPath(falda, Color(0xFFD9A66C))
            drawPath(falda, linea, style = Stroke(width = trazo, join = StrokeJoin.Round))
            // Rayas verticales de fibras
            for (i in -2..2) {
                drawLine(
                    Color(0xFF8D5524),
                    Offset(cx + i * w * 0.07f, h * 0.67f),
                    Offset(cx + i * w * 0.09f, h * 0.82f),
                    w * 0.016f
                )
            }
            if (!masc) {
                // Top floral femenino
                drawRoundRect(Color(0xFFEC407A), Offset(cx - w * 0.16f, h * 0.57f), Size(w * 0.32f, h * 0.09f), CornerRadius(10f, 10f))
            }
            // Collar de flores (Hei)
            val flores = listOf(Color(0xFFE91E63), Color(0xFFFFEB3B), Color(0xFFFF7043), Color(0xFFAB47BC), Color(0xFFFFEB3B))
            flores.forEachIndexed { idx, col ->
                val x = cx - w * 0.14f + idx * w * 0.07f
                val y = h * 0.58f + if (idx == 2) h * 0.025f else 0f
                drawCircle(col, w * 0.042f, Offset(x, y))
                drawCircle(Color.White, w * 0.014f, Offset(x, y))
            }
        }

        FiestaChile.WE_TRIPANTU -> {
            // Maküñ (poncho negro mapuche) o Küpam con faja roja
            val manto = Path().apply {
                moveTo(cx - w * 0.19f, h * 0.56f)
                lineTo(cx + w * 0.19f, h * 0.56f)
                lineTo(cx + w * 0.25f, h * 0.82f)
                lineTo(cx - w * 0.25f, h * 0.82f)
                close()
            }
            drawPath(manto, Color(0xFF232730))
            drawPath(manto, linea, style = Stroke(width = trazo, join = StrokeJoin.Round))

            if (masc) {
                // Franjas con diseño geométrico mapuche blanco y azul
                drawLine(Color(0xFF4FC3F7), Offset(cx - w * 0.20f, h * 0.65f), Offset(cx + w * 0.20f, h * 0.65f), h * 0.03f)
                drawLine(Color.White, Offset(cx - w * 0.22f, h * 0.74f), Offset(cx + w * 0.22f, h * 0.74f), h * 0.03f)
                drawLine(Color(0xFF4FC3F7), Offset(cx - w * 0.23f, h * 0.78f), Offset(cx + w * 0.23f, h * 0.78f), h * 0.02f)
            } else {
                // Faja roja trariwe + pectoral de plata trapelakucha
                drawRect(Color(0xFFC62828), Offset(cx - w * 0.21f, h * 0.70f), Size(w * 0.42f, h * 0.055f))
                drawCircle(Color(0xFFE0E0E0), w * 0.04f, Offset(cx, h * 0.61f))
                drawRect(Color(0xFFE0E0E0), Offset(cx - w * 0.025f, h * 0.64f), Size(w * 0.05f, h * 0.12f))
            }

            // Kultrún a la derecha
            drawCircle(Color(0xFFE6C280), w * 0.115f, Offset(cx + w * 0.29f, h * 0.69f))
            drawCircle(Color(0xFF6D4C41), w * 0.115f, Offset(cx + w * 0.29f, h * 0.69f), style = Stroke(width = trazo))
            drawLine(Color(0xFFC62828), Offset(cx + w * 0.19f, h * 0.69f), Offset(cx + w * 0.39f, h * 0.69f), w * 0.018f)
            drawLine(Color(0xFFC62828), Offset(cx + w * 0.29f, h * 0.59f), Offset(cx + w * 0.29f, h * 0.79f), w * 0.018f)
        }

        FiestaChile.CUASIMODO -> {
            // Esclavina blanca ceremonial con bordes dorados y cruz amarilla
            val esclavina = Path().apply {
                moveTo(cx - w * 0.20f, h * 0.55f)
                lineTo(cx + w * 0.20f, h * 0.55f)
                lineTo(cx + w * 0.29f, h * 0.80f)
                lineTo(cx, h * 0.84f)
                lineTo(cx - w * 0.29f, h * 0.80f)
                close()
            }
            drawPath(esclavina, Color(0xFFFAFAFA))
            drawPath(esclavina, Color(0xFFFFB300), style = Stroke(width = w * 0.03f, join = StrokeJoin.Round))
            // Cruz dorada al centro
            drawLine(Color(0xFFFFB300), Offset(cx, h * 0.60f), Offset(cx, h * 0.76f), w * 0.038f, StrokeCap.Round)
            drawLine(Color(0xFFFFB300), Offset(cx - w * 0.07f, h * 0.66f), Offset(cx + w * 0.07f, h * 0.66f), w * 0.038f, StrokeCap.Round)
            if (!masc) {
                // Borde celeste festivo abajo
                drawLine(Color(0xFF42A5F5), Offset(cx - w * 0.23f, h * 0.78f), Offset(cx + w * 0.23f, h * 0.78f), h * 0.025f)
            }
        }

        FiestaChile.CHILOE -> {
            // Poncho grueso de lana cruda chilota
            val ponchoLana = Path().apply {
                moveTo(cx - w * 0.20f, h * 0.55f)
                lineTo(cx + w * 0.20f, h * 0.55f)
                lineTo(cx + w * 0.26f, h * 0.80f)
                lineTo(cx - w * 0.26f, h * 0.80f)
                close()
            }
            drawPath(ponchoLana, Color(0xFFD7C2A3))
            drawPath(ponchoLana, linea, style = Stroke(width = trazo, join = StrokeJoin.Round))
            // Textura tejida café
            drawLine(Color(0xFF8D6E63), Offset(cx - w * 0.21f, h * 0.64f), Offset(cx + w * 0.21f, h * 0.64f), h * 0.028f)
            drawLine(Color(0xFF8D6E63), Offset(cx - w * 0.23f, h * 0.74f), Offset(cx + w * 0.23f, h * 0.74f), h * 0.028f)
            if (!masc) {
                // Falda azul marino asomando abajo
                drawRect(Color(0xFF283593), Offset(cx - w * 0.22f, h * 0.78f), Size(w * 0.44f, h * 0.05f))
            }
            // Barquito chilote a la izquierda
            val casco = Path().apply {
                moveTo(cx - w * 0.44f, h * 0.67f)
                lineTo(cx - w * 0.22f, h * 0.67f)
                lineTo(cx - w * 0.26f, h * 0.74f)
                lineTo(cx - w * 0.40f, h * 0.74f)
                close()
            }
            drawPath(casco, Color(0xFF8D5524))
            val vela = Path().apply {
                moveTo(cx - w * 0.33f, h * 0.51f)
                lineTo(cx - w * 0.24f, h * 0.66f)
                lineTo(cx - w * 0.41f, h * 0.66f)
                close()
            }
            drawPath(vela, Color.White)
            drawPath(vela, linea, style = Stroke(width = trazo * 0.75f))
        }
    }
}

private fun DrawScope.dibujarGorroFiesta(
    fiesta: FiestaChile,
    estilo: EstiloTraje,
    cx: Float,
    cy: Float,
    r: Float,
    w: Float,
    h: Float,
    trazo: Float
) {
    val masc = estilo == EstiloTraje.MASCULINO
    val linea = Color(0xFF3E2723)

    when (fiesta) {
        FiestaChile.FIESTAS_PATRIAS -> {
            if (masc) {
                // Chupalla de paja con cinta roja
                drawOval(Color(0xFFE6C27A), Offset(cx - w * 0.36f, cy - r * 1.12f), Size(w * 0.72f, h * 0.11f))
                drawOval(linea, Offset(cx - w * 0.36f, cy - r * 1.12f), Size(w * 0.72f, h * 0.11f), style = Stroke(width = trazo))
                drawRoundRect(Color(0xFFD4A857), Offset(cx - w * 0.18f, cy - r * 1.52f), Size(w * 0.36f, h * 0.13f), CornerRadius(14f, 14f))
                drawRoundRect(linea, Offset(cx - w * 0.18f, cy - r * 1.52f), Size(w * 0.36f, h * 0.13f), CornerRadius(14f, 14f), style = Stroke(width = trazo))
                drawRect(Color(0xFFC62828), Offset(cx - w * 0.175f, cy - r * 1.13f), Size(w * 0.35f, h * 0.032f))
            } else {
                // Corona de flores / copihues
                val yFlor = cy - r * 0.90f
                drawCircle(Color(0xFFE91E63), w * 0.068f, Offset(cx - w * 0.12f, yFlor))
                drawCircle(Color(0xFFD32F2F), w * 0.078f, Offset(cx, yFlor - h * 0.025f))
                drawCircle(Color(0xFFEC407A), w * 0.068f, Offset(cx + w * 0.12f, yFlor))
                drawCircle(Color(0xFFFFEB3B), w * 0.026f, Offset(cx - w * 0.12f, yFlor))
                drawCircle(Color(0xFFFFEB3B), w * 0.030f, Offset(cx, yFlor - h * 0.025f))
                drawCircle(Color(0xFFFFEB3B), w * 0.026f, Offset(cx + w * 0.12f, yFlor))
            }
        }

        FiestaChile.LA_TIRANA -> {
            // Corona ceremonial de Diablada con cuernos curvos y joyas
            val baseY = cy - r * 0.85f
            if (masc) {
                val cuernoIzq = Path().apply {
                    moveTo(cx - w * 0.14f, baseY)
                    quadraticTo(cx - w * 0.32f, baseY - h * 0.12f, cx - w * 0.22f, baseY - h * 0.22f)
                    quadraticTo(cx - w * 0.16f, baseY - h * 0.10f, cx - w * 0.06f, baseY)
                    close()
                }
                val cuernoDer = Path().apply {
                    moveTo(cx + w * 0.14f, baseY)
                    quadraticTo(cx + w * 0.32f, baseY - h * 0.12f, cx + w * 0.22f, baseY - h * 0.22f)
                    quadraticTo(cx + w * 0.16f, baseY - h * 0.10f, cx + w * 0.06f, baseY)
                    close()
                }
                drawPath(cuernoIzq, Color(0xFFD32F2F))
                drawPath(cuernoDer, Color(0xFFD32F2F))
                drawPath(cuernoIzq, linea, style = Stroke(width = trazo * 0.9f))
                drawPath(cuernoDer, linea, style = Stroke(width = trazo * 0.9f))
            }
            // Penacho / corona dorada con turquesa
            val corona = Path().apply {
                moveTo(cx - w * 0.20f, baseY + h * 0.02f)
                lineTo(cx - w * 0.14f, baseY - h * 0.13f)
                lineTo(cx, baseY - h * 0.19f)
                lineTo(cx + w * 0.14f, baseY - h * 0.13f)
                lineTo(cx + w * 0.20f, baseY + h * 0.02f)
                close()
            }
            drawPath(corona, Color(0xFFFFCA28))
            drawPath(corona, linea, style = Stroke(width = trazo, join = StrokeJoin.Round))
            drawCircle(Color(0xFF00ACC1), w * 0.045f, Offset(cx, baseY - h * 0.05f))
            drawCircle(Color(0xFFE91E63), w * 0.028f, Offset(cx - w * 0.11f, baseY - h * 0.03f))
            drawCircle(Color(0xFFE91E63), w * 0.028f, Offset(cx + w * 0.11f, baseY - h * 0.03f))
        }

        FiestaChile.TAPATI_RAPA_NUI -> {
            // Tocado de plumas (Hau) + flor de hibisco
            val baseY = cy - r * 0.88f
            val coloresPluma = listOf(Color(0xFFD84315), Color(0xFFFFB74D), Color(0xFFFFF3E0), Color(0xFFFFB74D), Color(0xFFD84315))
            coloresPluma.forEachIndexed { idx, col ->
                val dx = (idx - 2) * w * 0.085f
                val dy = if (idx == 2) -h * 0.18f else if (idx == 1 || idx == 3) -h * 0.15f else -h * 0.10f
                drawOval(
                    color = col,
                    topLeft = Offset(cx + dx - w * 0.045f, baseY + dy),
                    size = Size(w * 0.09f, h * 0.19f)
                )
                drawOval(
                    color = linea,
                    topLeft = Offset(cx + dx - w * 0.045f, baseY + dy),
                    size = Size(w * 0.09f, h * 0.19f),
                    style = Stroke(width = trazo * 0.7f)
                )
            }
            // Banda tejida
            drawRoundRect(Color(0xFF8D5524), Offset(cx - r * 0.92f, baseY - h * 0.01f), Size(r * 1.84f, h * 0.055f), CornerRadius(8f, 8f))
            if (!masc) {
                drawCircle(Color(0xFFE91E63), w * 0.075f, Offset(cx + r * 0.82f, baseY + h * 0.02f))
                drawCircle(Color(0xFFFFEB3B), w * 0.025f, Offset(cx + r * 0.82f, baseY + h * 0.02f))
            }
        }

        FiestaChile.WE_TRIPANTU -> {
            // Trarilonko (cintillo tradicional mapuche)
            val yBanda = cy - r * 0.68f
            drawRoundRect(
                color = if (masc) Color(0xFF1565C0) else Color(0xFFCFD8DC),
                topLeft = Offset(cx - r * 0.98f, yBanda),
                size = Size(r * 1.96f, h * 0.07f),
                cornerRadius = CornerRadius(10f, 10f)
            )
            drawRoundRect(
                color = linea,
                topLeft = Offset(cx - r * 0.98f, yBanda),
                size = Size(r * 1.96f, h * 0.07f),
                cornerRadius = CornerRadius(10f, 10f),
                style = Stroke(width = trazo * 0.85f)
            )
            // Monedas o rombos blancos
            for (i in -2..2) {
                drawCircle(
                    color = if (masc) Color.White else Color(0xFFECEFF1),
                    radius = w * 0.026f,
                    center = Offset(cx + i * w * 0.085f, yBanda + h * 0.035f)
                )
            }
        }

        FiestaChile.CUASIMODO -> {
            // Pañuelo blanco tradicional + chupalla encima (M) o lazo amarillo (F)
            drawArc(
                color = Color.White,
                startAngle = 195f,
                sweepAngle = 150f,
                useCenter = true,
                topLeft = Offset(cx - r * 1.08f, cy - r * 1.05f),
                size = Size(r * 2.16f, r * 1.35f)
            )
            if (masc) {
                drawOval(Color(0xFFE6C27A), Offset(cx - w * 0.34f, cy - r * 1.15f), Size(w * 0.68f, h * 0.10f))
                drawRoundRect(Color(0xFFD4A857), Offset(cx - w * 0.17f, cy - r * 1.50f), Size(w * 0.34f, h * 0.12f), CornerRadius(12f, 12f))
                drawRect(Color(0xFFFFB300), Offset(cx - w * 0.165f, cy - r * 1.16f), Size(w * 0.33f, h * 0.03f))
            } else {
                drawCircle(Color(0xFFFFCA28), w * 0.06f, Offset(cx + r * 0.78f, cy - r * 0.65f))
                drawCircle(Color.White, w * 0.025f, Offset(cx + r * 0.78f, cy - r * 0.65f))
            }
        }

        FiestaChile.CHILOE -> {
            // Gorro chilote de lana con pompón
            val colorGorro = if (masc) Color(0xFFD7C2A3) else Color(0xFFD88C7A)
            drawArc(
                color = colorGorro,
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = true,
                topLeft = Offset(cx - r * 1.02f, cy - r * 1.48f),
                size = Size(r * 2.04f, r * 1.55f)
            )
            drawArc(
                color = linea,
                startAngle = 180f,
                sweepAngle = 180f,
                useCenter = false,
                topLeft = Offset(cx - r * 1.02f, cy - r * 1.48f),
                size = Size(r * 2.04f, r * 1.55f),
                style = Stroke(width = trazo)
            )
            // Borde tejido acanalado
            drawRoundRect(
                color = Color(0xFFBCAAA4),
                topLeft = Offset(cx - r * 1.06f, cy - r * 0.80f),
                size = Size(r * 2.12f, h * 0.075f),
                cornerRadius = CornerRadius(10f, 10f)
            )
            drawRoundRect(
                color = linea,
                topLeft = Offset(cx - r * 1.06f, cy - r * 0.80f),
                size = Size(r * 2.12f, h * 0.075f),
                cornerRadius = CornerRadius(10f, 10f),
                style = Stroke(width = trazo)
            )
            // Pompón arriba
            drawCircle(Color(0xFFFFF8E1), w * 0.075f, Offset(cx, cy - r * 1.52f))
            drawCircle(linea, w * 0.075f, Offset(cx, cy - r * 1.52f), style = Stroke(width = trazo * 0.8f))
        }
    }
}

private fun DrawScope.dibujarCabezaChibi(
    tipo: MascotaTipo,
    paleta: PaletaChibi,
    cx: Float,
    cy: Float,
    r: Float
) {
    val trazo = r * 0.085f

    // 1. Orejas o cresta características de cada especie
    when (tipo) {
        MascotaTipo.GATO -> {
            val orejaIzq = Path().apply {
                moveTo(cx - r * 0.86f, cy - r * 0.25f)
                lineTo(cx - r * 0.94f, cy - r * 1.24f)
                lineTo(cx - r * 0.18f, cy - r * 0.84f)
                close()
            }
            val orejaDer = Path().apply {
                moveTo(cx + r * 0.86f, cy - r * 0.25f)
                lineTo(cx + r * 0.94f, cy - r * 1.24f)
                lineTo(cx + r * 0.18f, cy - r * 0.84f)
                close()
            }
            drawPath(orejaIzq, paleta.cuerpo)
            drawPath(orejaDer, paleta.cuerpo)
            drawPath(orejaIzq, paleta.linea, style = Stroke(width = trazo, join = StrokeJoin.Round))
            drawPath(orejaDer, paleta.linea, style = Stroke(width = trazo, join = StrokeJoin.Round))

            val innerIzq = Path().apply {
                moveTo(cx - r * 0.74f, cy - r * 0.42f)
                lineTo(cx - r * 0.80f, cy - r * 1.00f)
                lineTo(cx - r * 0.34f, cy - r * 0.76f)
                close()
            }
            val innerDer = Path().apply {
                moveTo(cx + r * 0.74f, cy - r * 0.42f)
                lineTo(cx + r * 0.80f, cy - r * 1.00f)
                lineTo(cx + r * 0.34f, cy - r * 0.76f)
                close()
            }
            drawPath(innerIzq, paleta.orejaInterna)
            drawPath(innerDer, paleta.orejaInterna)
        }

        MascotaTipo.PERRO -> {
            // Orejas largas y caídas de perrito
            drawOval(paleta.orejaInterna, Offset(cx - r * 1.26f, cy - r * 0.42f), Size(r * 0.54f, r * 1.12f))
            drawOval(paleta.linea, Offset(cx - r * 1.26f, cy - r * 0.42f), Size(r * 0.54f, r * 1.12f), style = Stroke(width = trazo))
            drawOval(paleta.orejaInterna, Offset(cx + r * 0.72f, cy - r * 0.42f), Size(r * 0.54f, r * 1.12f))
            drawOval(paleta.linea, Offset(cx + r * 0.72f, cy - r * 0.42f), Size(r * 0.54f, r * 1.12f), style = Stroke(width = trazo))
        }

        MascotaTipo.HAMSTER -> {
            // Orejas redonditas pequeñas arriba
            drawCircle(paleta.cuerpo, r * 0.30f, Offset(cx - r * 0.74f, cy - r * 0.78f))
            drawCircle(paleta.linea, r * 0.30f, Offset(cx - r * 0.74f, cy - r * 0.78f), style = Stroke(width = trazo))
            drawCircle(paleta.orejaInterna, r * 0.16f, Offset(cx - r * 0.74f, cy - r * 0.78f))

            drawCircle(paleta.cuerpo, r * 0.30f, Offset(cx + r * 0.74f, cy - r * 0.78f))
            drawCircle(paleta.linea, r * 0.30f, Offset(cx + r * 0.74f, cy - r * 0.78f), style = Stroke(width = trazo))
            drawCircle(paleta.orejaInterna, r * 0.16f, Offset(cx + r * 0.74f, cy - r * 0.78f))
        }

        MascotaTipo.CUY -> {
            // Orejitas pétalo ligeramente caídas a los costados (típicas de cuy)
            drawOval(paleta.acento, Offset(cx - r * 1.16f, cy - r * 0.48f), Size(r * 0.46f, r * 0.56f))
            drawOval(paleta.linea, Offset(cx - r * 1.16f, cy - r * 0.48f), Size(r * 0.46f, r * 0.56f), style = Stroke(width = trazo))
            drawOval(paleta.secundario, Offset(cx + r * 0.70f, cy - r * 0.48f), Size(r * 0.46f, r * 0.56f))
            drawOval(paleta.linea, Offset(cx + r * 0.70f, cy - r * 0.48f), Size(r * 0.46f, r * 0.56f), style = Stroke(width = trazo))
        }

        MascotaTipo.LORO -> {
            // Cresta de 3 plumas rojas y amarillas
            drawOval(Color(0xFFE53935), Offset(cx - r * 0.24f, cy - r * 1.28f), Size(r * 0.34f, r * 0.46f))
            drawOval(Color(0xFFFFCA28), Offset(cx - r * 0.02f, cy - r * 1.20f), Size(r * 0.30f, r * 0.38f))
        }
    }

    // 2. Forma de la cabeza según especie
    when (tipo) {
        MascotaTipo.HAMSTER -> {
            // Cachetes gorditos muy reconocibles
            drawOval(paleta.cuerpo, Offset(cx - r * 1.14f, cy - r * 0.18f), Size(r * 2.28f, r * 1.22f))
            drawCircle(paleta.cuerpo, r * 0.96f, Offset(cx, cy - r * 0.06f))
            drawOval(paleta.secundario, Offset(cx - r * 1.02f, cy + r * 0.02f), Size(r * 2.04f, r * 0.96f))
            drawOval(paleta.linea, Offset(cx - r * 1.14f, cy - r * 0.18f), Size(r * 2.28f, r * 1.22f), style = Stroke(width = trazo))
            drawArc(
                paleta.linea, 185f, 170f, false,
                Offset(cx - r * 0.96f, cy - r * 1.02f), Size(r * 1.92f, r * 1.92f),
                style = Stroke(width = trazo, cap = StrokeCap.Round)
            )
        }

        MascotaTipo.CUY -> {
            // Cabeza ovalada tricolor clásica de cobayo (crema + mancha café + mancha naranja)
            drawOval(paleta.cuerpo, Offset(cx - r * 1.04f, cy - r * 0.88f), Size(r * 2.08f, r * 1.82f))
            // Mancha café lado izquierdo
            drawArc(
                color = paleta.acento,
                startAngle = 145f,
                sweepAngle = 100f,
                useCenter = true,
                topLeft = Offset(cx - r * 1.02f, cy - r * 0.86f),
                size = Size(r * 1.50f, r * 1.55f)
            )
            drawArc(
                color = paleta.secundario,
                startAngle = -55f,
                sweepAngle = 95f,
                useCenter = true,
                topLeft = Offset(cx - r * 0.45f, cy - r * 0.86f),
                size = Size(r * 1.48f, r * 1.55f)
            )
            drawOval(paleta.cuerpo, Offset(cx - r * 0.34f, cy - r * 0.82f), Size(r * 0.68f, r * 1.70f))
            drawOval(paleta.linea, Offset(cx - r * 1.04f, cy - r * 0.88f), Size(r * 2.08f, r * 1.82f), style = Stroke(width = trazo))
        }

        else -> {
            drawCircle(paleta.cuerpo, r, Offset(cx, cy))

            if (tipo == MascotaTipo.PERRO) {
                drawOval(paleta.acento.copy(alpha = 0.75f), Offset(cx + r * 0.08f, cy - r * 0.48f), Size(r * 0.62f, r * 0.66f))
            }

            if (tipo == MascotaTipo.GATO) {
                drawLine(paleta.acento, Offset(cx, cy - r * 0.90f), Offset(cx, cy - r * 0.56f), r * 0.11f, StrokeCap.Round)
                drawLine(paleta.acento, Offset(cx - r * 0.24f, cy - r * 0.84f), Offset(cx - r * 0.18f, cy - r * 0.58f), r * 0.09f, StrokeCap.Round)
                drawLine(paleta.acento, Offset(cx + r * 0.24f, cy - r * 0.84f), Offset(cx + r * 0.18f, cy - r * 0.58f), r * 0.09f, StrokeCap.Round)
            }

            if (tipo == MascotaTipo.LORO) {
                drawOval(Color(0xFFFFE082), Offset(cx - r * 0.74f, cy - r * 0.36f), Size(r * 1.48f, r * 1.12f))
                drawOval(Color(0xFFFF7043).copy(alpha = 0.65f), Offset(cx - r * 0.60f, cy - r * 0.82f), Size(r * 1.20f, r * 0.42f))
            } else {
                drawOval(paleta.secundario, Offset(cx - r * 0.54f, cy + r * 0.02f), Size(r * 1.08f, r * 0.72f))
            }

            drawCircle(paleta.linea, r, Offset(cx, cy), style = Stroke(width = trazo))
        }
    }

    val ojoY = cy - r * 0.10f
    val ojoX = r * 0.38f
    drawCircle(paleta.linea, r * 0.165f, Offset(cx - ojoX, ojoY))
    drawCircle(paleta.linea, r * 0.165f, Offset(cx + ojoX, ojoY))
    drawCircle(Color.White, r * 0.065f, Offset(cx - ojoX - r * 0.045f, ojoY - r * 0.055f))
    drawCircle(Color.White, r * 0.065f, Offset(cx + ojoX - r * 0.045f, ojoY - r * 0.055f))
    drawCircle(Color.White, r * 0.028f, Offset(cx - ojoX + r * 0.05f, ojoY + r * 0.055f))
    drawCircle(Color.White, r * 0.028f, Offset(cx + ojoX + r * 0.05f, ojoY + r * 0.055f))

    drawOval(Color(0xFFFF8A80).copy(alpha = 0.55f), Offset(cx - r * 0.78f, cy + r * 0.10f), Size(r * 0.30f, r * 0.18f))
    drawOval(Color(0xFFFF8A80).copy(alpha = 0.55f), Offset(cx + r * 0.48f, cy + r * 0.10f), Size(r * 0.30f, r * 0.18f))

    when (tipo) {
        MascotaTipo.LORO -> {
            val picoSup = Path().apply {
                moveTo(cx - r * 0.24f, cy + r * 0.08f)
                quadraticTo(cx, cy - r * 0.06f, cx + r * 0.24f, cy + r * 0.08f)
                quadraticTo(cx + r * 0.16f, cy + r * 0.46f, cx, cy + r * 0.50f)
                quadraticTo(cx - r * 0.16f, cy + r * 0.46f, cx - r * 0.24f, cy + r * 0.08f)
                close()
            }
            drawPath(picoSup, Color(0xFFFF9800))
            drawPath(picoSup, paleta.linea, style = Stroke(width = trazo * 0.85f, join = StrokeJoin.Round))
            drawArc(
                Color(0xFFE65100), 15f, 150f, false,
                Offset(cx - r * 0.14f, cy + r * 0.22f), Size(r * 0.28f, r * 0.20f),
                style = Stroke(width = trazo * 0.7f, cap = StrokeCap.Round)
            )
        }

        MascotaTipo.GATO -> {
            val nariz = Path().apply {
                moveTo(cx - r * 0.11f, cy + r * 0.10f)
                lineTo(cx + r * 0.11f, cy + r * 0.10f)
                lineTo(cx, cy + r * 0.23f)
                close()
            }
            drawPath(nariz, Color(0xFFF06292))
            drawArc(paleta.linea, 0f, 180f, false, Offset(cx - r * 0.20f, cy + r * 0.20f), Size(r * 0.20f, r * 0.18f), style = Stroke(width = trazo * 0.8f, cap = StrokeCap.Round))
            drawArc(paleta.linea, 0f, 180f, false, Offset(cx, cy + r * 0.20f), Size(r * 0.20f, r * 0.18f), style = Stroke(width = trazo * 0.8f, cap = StrokeCap.Round))

            // Bigotes
            drawLine(paleta.linea, Offset(cx - r * 0.62f, cy + r * 0.14f), Offset(cx - r * 1.12f, cy + r * 0.08f), trazo * 0.65f, StrokeCap.Round)
            drawLine(paleta.linea, Offset(cx - r * 0.62f, cy + r * 0.28f), Offset(cx - r * 1.10f, cy + r * 0.34f), trazo * 0.65f, StrokeCap.Round)
            drawLine(paleta.linea, Offset(cx + r * 0.62f, cy + r * 0.14f), Offset(cx + r * 1.12f, cy + r * 0.08f), trazo * 0.65f, StrokeCap.Round)
            drawLine(paleta.linea, Offset(cx + r * 0.62f, cy + r * 0.28f), Offset(cx + r * 1.10f, cy + r * 0.34f), trazo * 0.65f, StrokeCap.Round)
        }

        MascotaTipo.PERRO -> {
            // Nariz oscura brillante + sonrisa + lengüita rosada
            drawOval(Color(0xFF3E2723), Offset(cx - r * 0.16f, cy + r * 0.06f), Size(r * 0.32f, r * 0.22f))
            drawOval(Color(0xFFFF8A80), Offset(cx - r * 0.10f, cy + r * 0.36f), Size(r * 0.20f, r * 0.22f))
            drawArc(paleta.linea, 15f, 150f, false, Offset(cx - r * 0.24f, cy + r * 0.20f), Size(r * 0.48f, r * 0.24f), style = Stroke(width = trazo * 0.85f, cap = StrokeCap.Round))
        }

        MascotaTipo.CUY -> {
            // Hocico rosado en Y típico de cuy
            drawOval(Color(0xFFF48FB1), Offset(cx - r * 0.13f, cy + r * 0.10f), Size(r * 0.26f, r * 0.17f))
            drawLine(paleta.linea, Offset(cx, cy + r * 0.27f), Offset(cx, cy + r * 0.40f), trazo * 0.8f, StrokeCap.Round)
            drawLine(paleta.linea, Offset(cx, cy + r * 0.40f), Offset(cx - r * 0.14f, cy + r * 0.48f), trazo * 0.8f, StrokeCap.Round)
            drawLine(paleta.linea, Offset(cx, cy + r * 0.40f), Offset(cx + r * 0.14f, cy + r * 0.48f), trazo * 0.8f, StrokeCap.Round)
        }

        MascotaTipo.HAMSTER -> {
            // Naricita chiquita rosada + dientecito tierno
            drawOval(Color(0xFFF06292), Offset(cx - r * 0.10f, cy + r * 0.08f), Size(r * 0.20f, r * 0.14f))
            drawRect(Color.White, Offset(cx - r * 0.07f, cy + r * 0.34f), Size(r * 0.14f, r * 0.13f))
            drawArc(paleta.linea, 15f, 150f, false, Offset(cx - r * 0.18f, cy + r * 0.20f), Size(r * 0.36f, r * 0.20f), style = Stroke(width = trazo * 0.8f, cap = StrokeCap.Round))
        }
    }
}