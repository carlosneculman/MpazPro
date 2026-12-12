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
import cl.duoc.mpazpro.nativo.LocalLectorAccesible

@Composable
fun AjustesPrincipalScreen(
    ajustesRepositorio: AjustesRepositorio,
    onIrAMascota: () -> Unit,
    onIrAColores: () -> Unit = {},
    onIrAModoInclusivo: () -> Unit,
    onVolver: (() -> Unit)? = null
) {
    val estado by ajustesRepositorio.estado.collectAsState()
    val haptic = LocalHapticFeedback.current
    val lector = LocalLectorAccesible.current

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
        if (onVolver != null) {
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
                    text = "Ajustes",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
        } else {
            Text(
                text = "Ajustes",
                fontSize = 26.sp,
                fontWeight = FontWeight.ExtraBold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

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
                if (estado.tocaYEscucha) {
                    lector?.hablar("Abriendo Mi mascota", estado.vozEstiloLoquendo)
                }
                onIrAMascota()
            }
        )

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
                "Colores personalizados activos · Fondo y materias"
            } else {
                "Elige colores de fondo y materias"
            },
            onClick = {
                vibrarSiActivo()
                if (estado.tocaYEscucha) {
                    lector?.hablar("Abriendo Personalización de color", estado.vozEstiloLoquendo)
                }
                onIrAColores()
            }
        )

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
            subtitulo = "${estado.etiquetaTamanoLetra} · Tema ${estado.tema.titulo.lowercase()}",
            onClick = {
                vibrarSiActivo()
                if (estado.tocaYEscucha) {
                    lector?.hablar("Abriendo Modo inclusivo", estado.vozEstiloLoquendo)
                }
                onIrAModoInclusivo()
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
    val lector = LocalLectorAccesible.current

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
            Column {
                Text(
                    text = "Modo inclusivo",
                    fontSize = 22.sp,
                    fontWeight = FontWeight.ExtraBold,
                    color = MaterialTheme.colorScheme.onBackground
                )
                Text(
                    text = "Accesibilidad y personalización",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.7f)
                )
            }
        }

        Text(
            text = "Accesibilidad de Audio (Para alumnos ciegos)",
            fontSize = 15.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.onBackground
        )

        TarjetaSwitchAjuste(
            titulo = "Audio al ingresar a la app",
            subtitulo = "Al entrar, el comando de audio te habla y guía",
            icono = Icons.Default.VolumeUp,
            checked = estado.audioAlIngresar,
            onCheckedChange = { activo ->
                vibrarSiActivo()
                ajustesRepositorio.setAudioAlIngresar(activo)
                if (activo) {
                    lector?.hablar("Audio al ingresar activado.", estado.vozEstiloLoquendo)
                }
            }
        )

        TarjetaSwitchAjuste(
            titulo = "Toca y escucha (Lector de pantalla)",
            subtitulo = "Toca una vez para saber qué es. Mantén presionado para leer el texto completo.",
            icono = Icons.Default.TouchApp,
            checked = estado.tocaYEscucha,
            onCheckedChange = { activo ->
                vibrarSiActivo()
                ajustesRepositorio.setTocaYEscucha(activo)
                if (activo) {
                    lector?.hablar(
                        "Toca y escucha activado. Toca una vez para escuchar qué elemento es, o mantén presionado para leer el texto completo.",
                        estado.vozEstiloLoquendo
                    )
                }
            }
        )

        Card(
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(14.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Icon(
                            Icons.Default.RecordVoiceOver,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Column {
                            Text(
                                text = "Voz estilo Loquendo (Jorge)",
                                fontSize = 15.sp,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onSurface
                            )
                            Text(
                                text = if (estado.vozEstiloLoquendo) "Narrador Loquendo activo" else "Voz estándar del teléfono",
                                fontSize = 12.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                            )
                        }
                    }
                    Switch(
                        checked = estado.vozEstiloLoquendo,
                        onCheckedChange = {
                            vibrarSiActivo()
                            ajustesRepositorio.setVozEstiloLoquendo(it)
                        }
                    )
                }

                OutlinedButton(
                    onClick = {
                        vibrarSiActivo()
                        lector?.hablar(
                            texto = "Hola, soy ${estado.nombreMascotaFormateado}. Así te voy a guiar y leer tus lecciones en la aplicación.",
                            estiloLoquendo = estado.vozEstiloLoquendo
                        )
                    },
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp)
                ) {
                    Icon(Icons.Default.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Probar voz ahora", fontWeight = FontWeight.Bold)
                }
            }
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
private fun TarjetaSwitchAjuste(
    titulo: String,
    subtitulo: String,
    icono: ImageVector,
    checked: Boolean,
    onCheckedChange: (Boolean) -> Unit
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
                .padding(horizontal = 14.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icono,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(24.dp)
            )
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = titulo,
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitulo,
                    fontSize = 12.sp,
                    lineHeight = 16.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            Switch(
                checked = checked,
                onCheckedChange = onCheckedChange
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
                    fontSize = 15.sp,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = subtitulo,
                    fontSize = 12.sp,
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