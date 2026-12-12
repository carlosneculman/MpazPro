package cl.duoc.mpazpro.ui.ajustes

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun AjustesPrincipalScreen(
    ajustesRepositorio: AjustesRepositorio,
    onIrAMascota: () -> Unit,
    onIrAColores: () -> Unit = {},
    onIrAModoInclusivo: () -> Unit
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
            .padding(horizontal = 16.dp, vertical = 20.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(
            text = "Ajustes",
            fontSize = 26.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground
        )

        // Módulo 1: Mi mascota
        TarjetaModuloAjuste(
            icono = {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.surfaceVariant),
                    contentAlignment = Alignment.Center
                ) {
                    MascotaChibiCuerpoCompleto(
                        tipo = estado.mascota,
                        estilo = estado.estiloTraje,
                        gorro = estado.gorroPuesto,
                        polera = estado.poleraPuesta,
                        zapatos = estado.zapatosPuestos,
                        fiesta = estado.fiestaSeleccionada,
                        tamano = 54.dp
                    )
                }
            },
            titulo = "Mi mascota",
            subtitulo = "${estado.descripcionMascota} · ${estado.fiestaSeleccionada.titulo}",
            onClick = {
                vibrarSiActivo()
                onIrAMascota()
            }
        )

        // Módulo 2: Personalización de color
        TarjetaModuloAjuste(
            icono = {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primary.copy(alpha = 0.14f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Palette,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(30.dp)
                    )
                }
            },
            titulo = "Personalización de color",
            subtitulo = if (estado.tieneColoresPersonalizados) {
                "Colores personalizados activos"
            } else {
                "Elige colores de fondo y materias"
            },
            onClick = {
                vibrarSiActivo()
                onIrAColores()
            }
        )

        // Módulo 3: Modo inclusivo
        TarjetaModuloAjuste(
            icono = {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.25f)),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Accessibility,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(30.dp)
                    )
                }
            },
            titulo = "Modo inclusivo",
            subtitulo = if (estado.filtroColor != FiltroColor.SIN_FILTRO) {
                "${estado.resumenModoInclusivo} · ${estado.filtroColor.titulo}"
            } else {
                estado.resumenModoInclusivo
            },
            onClick = {
                vibrarSiActivo()
                onIrAModoInclusivo()
            }
        )

        Spacer(modifier = Modifier.height(4.dp))

        Text(
            text = "Ayudas rápidas",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        TarjetaCheckboxAjuste(
            titulo = "Lectura en voz alta",
            subtitulo = "Tu mascota lee todo por ti",
            icono = Icons.Default.VolumeUp,
            checked = estado.lecturaVozAlta,
            onCheckedChange = {
                vibrarSiActivo()
                ajustesRepositorio.setLecturaVozAlta(it)
            }
        )

        TarjetaCheckboxAjuste(
            titulo = "Comandos de voz",
            subtitulo = "Di «siguiente» o «repetir»",
            icono = Icons.Default.Hearing,
            checked = estado.comandosVoz,
            onCheckedChange = {
                vibrarSiActivo()
                ajustesRepositorio.setComandosVoz(it)
            }
        )

        TarjetaCheckboxAjuste(
            titulo = "Recordatorio de estudio",
            subtitulo = "Todos los días a las 4:30 p. m.",
            icono = Icons.Default.Alarm,
            checked = estado.recordatorioEstudio,
            onCheckedChange = {
                vibrarSiActivo()
                ajustesRepositorio.setRecordatorioEstudio(it)
            }
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
fun ModoInclusivoScreen(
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

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 16.dp, vertical = 18.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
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
                text = "Modo inclusivo",
                fontSize = 22.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        Text(
            text = "Atajos: toca lo que se parece a ti",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            TarjetaAtajoInclusivo(
                titulo = "Veo las letras chicas",
                subtitulo = "Letra grande y más espacio",
                icono = Icons.Default.FormatSize,
                activo = estado.escalaTexto >= 1.25f,
                modifier = Modifier.weight(1f),
                onClick = {
                    vibrarSiActivo()
                    ajustesRepositorio.aplicarAtajoLetrasChicas()
                }
            )
            TarjetaAtajoInclusivo(
                titulo = "Me molesta la luz",
                subtitulo = "Fondo oscuro y suave",
                icono = Icons.Default.DarkMode,
                activo = estado.tema == TemaPantalla.OSCURO,
                modifier = Modifier.weight(1f),
                onClick = {
                    vibrarSiActivo()
                    ajustesRepositorio.aplicarAtajoMolestaLuz()
                }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            TarjetaAtajoInclusivo(
                titulo = "Confundo colores",
                subtitulo = "Íconos y colores seguros",
                icono = Icons.Default.ColorLens,
                activo = estado.filtroColor != FiltroColor.SIN_FILTRO,
                modifier = Modifier.weight(1f),
                onClick = {
                    vibrarSiActivo()
                    ajustesRepositorio.aplicarAtajoConfundoColores()
                }
            )
            TarjetaAtajoInclusivo(
                titulo = "Prefiero escuchar",
                subtitulo = "Voz y descripciones",
                icono = Icons.Default.VolumeUp,
                activo = estado.lecturaVozAlta && estado.comandosVoz,
                modifier = Modifier.weight(1f),
                onClick = {
                    vibrarSiActivo()
                    ajustesRepositorio.aplicarAtajoPrefieroEscuchar()
                }
            )
        }

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Text(
                    text = "Tamaño de letra",
                    fontWeight = FontWeight.Bold,
                    fontSize = 15.sp,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Text(
                        text = "a",
                        fontSize = 14.sp,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.onSurface
                    )
                    Slider(
                        value = estado.escalaTexto,
                        onValueChange = { ajustesRepositorio.setEscalaTexto(it) },
                        valueRange = 0.85f..1.35f,
                        modifier = Modifier.weight(1f)
                    )
                    Text(
                        text = "A",
                        fontSize = 24.sp,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.primary
                    )
                }

                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier.padding(12.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        MascotaChibiAvatar(
                            tipo = estado.mascota,
                            saludando = true,
                            tamano = 48.dp
                        )
                        Column {
                            Text(
                                text = "¡Hola, soy ${estado.nombreMascotaFormateado}!",
                                fontSize = (16 * estado.escalaTexto).sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = "Así se leerán los textos en la app.",
                                fontSize = (13 * estado.escalaTexto).sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.75f)
                            )
                        }
                    }
                }
            }
        }

        Text(
            text = "Colores de la pantalla",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            TarjetaTemaPreview(
                tema = TemaPantalla.NORMAL,
                fondo = Color(0xFFFFF8E8),
                texto = Color(0xFF1B1E28),
                seleccionado = estado.tema == TemaPantalla.NORMAL && estado.colorFondoPersonalizado == null,
                modifier = Modifier.weight(1f),
                onClick = {
                    vibrarSiActivo()
                    ajustesRepositorio.elegirTema(TemaPantalla.NORMAL)
                }
            )
            TarjetaTemaPreview(
                tema = TemaPantalla.OSCURO,
                fondo = Color(0xFF2B303A),
                texto = Color.White,
                seleccionado = estado.tema == TemaPantalla.OSCURO,
                modifier = Modifier.weight(1f),
                onClick = {
                    vibrarSiActivo()
                    ajustesRepositorio.elegirTema(TemaPantalla.OSCURO)
                }
            )
            TarjetaTemaPreview(
                tema = TemaPantalla.CONTRASTE,
                fondo = Color.Black,
                texto = Color(0xFFFFEA00),
                seleccionado = estado.tema == TemaPantalla.CONTRASTE,
                modifier = Modifier.weight(1f),
                onClick = {
                    vibrarSiActivo()
                    ajustesRepositorio.elegirTema(TemaPantalla.CONTRASTE)
                }
            )
            TarjetaTemaPreview(
                tema = TemaPantalla.INVERTIDO,
                fondo = Color(0xFF0E2A42),
                texto = Color(0xFFE0F2FE),
                seleccionado = estado.tema == TemaPantalla.INVERTIDO,
                modifier = Modifier.weight(1f),
                onClick = {
                    vibrarSiActivo()
                    ajustesRepositorio.elegirTema(TemaPantalla.INVERTIDO)
                }
            )
        }

        Text(
            text = "Filtros de daltonismo",
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onBackground
        )

        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf(
                    FiltroColor.SIN_FILTRO,
                    FiltroColor.ROJO_VERDE,
                    FiltroColor.AZUL_AMARILLO
                ).forEach { filtro ->
                    ChipFiltroColor(
                        filtro = filtro,
                        seleccionado = estado.filtroColor == filtro,
                        onClick = {
                            vibrarSiActivo()
                            ajustesRepositorio.elegirFiltroColor(filtro)
                        }
                    )
                }
            }
            ChipFiltroColor(
                filtro = FiltroColor.GRISES,
                seleccionado = estado.filtroColor == FiltroColor.GRISES,
                onClick = {
                    vibrarSiActivo()
                    ajustesRepositorio.elegirFiltroColor(FiltroColor.GRISES)
                }
            )
        }

        TarjetaCheckboxAjuste(
            titulo = "Subtítulos y lengua de señas",
            subtitulo = "En cada audio",
            checked = estado.subtitulosYSenas,
            onCheckedChange = {
                vibrarSiActivo()
                ajustesRepositorio.setSubtitulosYSenas(it)
            }
        )

        TarjetaCheckboxAjuste(
            titulo = "Avisos con vibración y luz",
            subtitulo = "Sin depender del sonido",
            checked = estado.avisosVibracionYLuz,
            onCheckedChange = {
                ajustesRepositorio.setAvisosVibracionYLuz(it)
                if (it) haptic.performHapticFeedback(HapticFeedbackType.LongPress)
            }
        )

        Spacer(modifier = Modifier.height(16.dp))
    }
}

@Composable
private fun TarjetaModuloAjuste(
    icono: @Composable () -> Unit,
    titulo: String,
    subtitulo: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            icono()
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titulo,
                    fontSize = 17.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = subtitulo,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
            Icon(
                imageVector = Icons.Default.ChevronRight,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                modifier = Modifier.size(26.dp)
            )
        }
    }
}

@Composable
internal fun TarjetaCheckboxAjuste(
    titulo: String,
    subtitulo: String,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit,
    icono: ImageVector? = null
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onCheckedChange(!checked) },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 14.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            if (icono != null) {
                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(24.dp)
                )
                Spacer(modifier = Modifier.width(12.dp))
            }
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titulo,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitulo,
                    fontSize = 13.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
            Checkbox(
                checked = checked,
                onCheckedChange = onCheckedChange
            )
        }
    }
}

@Composable
private fun TarjetaAtajoInclusivo(
    titulo: String,
    subtitulo: String,
    icono: ImageVector,
    activo: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.heightIn(min = 104.dp),
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = if (activo) BorderStroke(2.dp, MaterialTheme.colorScheme.primary) else null
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Text(
                text = titulo,
                fontSize = 14.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onSurface
            )
            Text(
                text = subtitulo,
                fontSize = 12.sp,
                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
private fun TarjetaTemaPreview(
    tema: TemaPantalla,
    fondo: Color,
    texto: Color,
    seleccionado: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        modifier = modifier.height(74.dp),
        shape = RoundedCornerShape(14.dp),
        color = fondo,
        border = BorderStroke(
            width = if (seleccionado) 3.dp else 1.dp,
            color = if (seleccionado) MaterialTheme.colorScheme.primary else Color.Gray.copy(alpha = 0.35f)
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Aa",
                fontSize = 18.sp,
                fontWeight = FontWeight.ExtraBold,
                color = texto
            )
            Text(
                text = if (seleccionado) "${tema.titulo} ✓" else tema.titulo,
                fontSize = 11.sp,
                fontWeight = FontWeight.Bold,
                color = texto,
                textAlign = TextAlign.Center,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun ChipFiltroColor(
    filtro: FiltroColor,
    seleccionado: Boolean,
    onClick: () -> Unit
) {
    Surface(
        onClick = onClick,
        shape = RoundedCornerShape(50),
        color = if (seleccionado) {
            MaterialTheme.colorScheme.primary.copy(alpha = 0.16f)
        } else {
            MaterialTheme.colorScheme.surface
        },
        border = BorderStroke(
            width = 1.5.dp,
            color = MaterialTheme.colorScheme.primary
        )
    ) {
        Text(
            text = if (seleccionado) "${filtro.titulo} ✓" else filtro.titulo,
            fontSize = 13.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.primary,
            modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
        )
    }
}