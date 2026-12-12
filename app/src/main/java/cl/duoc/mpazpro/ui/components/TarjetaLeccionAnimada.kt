package cl.duoc.mpazpro.ui.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.FastOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.scaleIn
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.duoc.mpazpro.domain.EstadoLeccion
import cl.duoc.mpazpro.domain.Leccion
import cl.duoc.mpazpro.nativo.LocalLectorAccesible
import cl.duoc.mpazpro.nativo.LocalTocaYEscucha
import cl.duoc.mpazpro.nativo.LocalVozLoquendo
import kotlinx.coroutines.delay

@Composable
fun TarjetaLeccionAnimada(
    leccion: Leccion,
    colorPrincipal: Color,
    esRecienDesbloqueada: Boolean,
    onAnimacionTerminada: () -> Unit,
    onClick: () -> Unit
) {
    val lector = LocalLectorAccesible.current
    val tocaYEscucha = LocalTocaYEscucha.current
    val vozLoquendo = LocalVozLoquendo.current

    var faseDesbloqueo by remember(leccion.numero, esRecienDesbloqueada) {
        mutableIntStateOf(if (esRecienDesbloqueada) 1 else 0)
    }

    LaunchedEffect(leccion.numero, esRecienDesbloqueada) {
        if (esRecienDesbloqueada) {
            faseDesbloqueo = 1
            if (tocaYEscucha) {
                lector?.hablar("¡Nueva etapa desbloqueada! ${leccion.titulo}", vozLoquendo)
            }
            delay(950)
            faseDesbloqueo = 2
            delay(500)
            faseDesbloqueo = 0
            onAnimacionTerminada()
        }
    }

    val estaBloqueada = leccion.estado == EstadoLeccion.BLOQUEADA
    val mostrandoDestello = faseDesbloqueo == 1

    val colorFondo by animateColorAsState(
        targetValue = when {
            estaBloqueada -> Color(0xFF111318)
            mostrandoDestello -> Color(0xFF1C2230)
            else -> MaterialTheme.colorScheme.surface
        },
        animationSpec = tween(durationMillis = 550, easing = FastOutSlowInEasing),
        label = "fondoLeccion"
    )

    val colorBorde by animateColorAsState(
        targetValue = when {
            mostrandoDestello -> Color(0xFFFFD54F)
            faseDesbloqueo == 2 -> colorPrincipal
            estaBloqueada -> Color(0xFF262A34)
            else -> Color.Transparent
        },
        animationSpec = tween(durationMillis = 450),
        label = "bordeLeccion"
    )

    val escala by animateFloatAsState(
        targetValue = when (faseDesbloqueo) {
            1 -> 1.03f
            2 -> 1.015f
            else -> 1f
        },
        animationSpec = tween(durationMillis = 350, easing = FastOutSlowInEasing),
        label = "escalaLeccion"
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .scale(escala)
            .clickable {
                if (estaBloqueada) {
                    if (tocaYEscucha) {
                        lector?.hablar(
                            "Etapa bloqueada. Completa la etapa anterior para desbloquearla.",
                            vozLoquendo
                        )
                    }
                } else if (!mostrandoDestello) {
                    onClick()
                }
            },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = colorFondo),
        border = if (colorBorde != Color.Transparent) BorderStroke(2.dp, colorBorde) else null,
        elevation = CardDefaults.cardElevation(
            defaultElevation = when {
                mostrandoDestello -> 8.dp
                estaBloqueada -> 0.dp
                else -> 2.dp
            }
        )
    ) {
        AnimatedContent(
            targetState = when {
                estaBloqueada -> "BLOQUEADA"
                mostrandoDestello -> "DESBLOQUEANDO"
                else -> "VISIBLE"
            },
            transitionSpec = {
                (fadeIn(tween(400)) + scaleIn(initialScale = 0.96f, animationSpec = tween(400)))
                    .togetherWith(fadeOut(tween(250)))
            },
            label = "contenidoLeccion"
        ) { estadoVisual ->
            when (estadoVisual) {
                "BLOQUEADA" -> {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.Lock,
                            contentDescription = "Bloqueado",
                            tint = Color(0xFF9CA3AF),
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "BLOQUEADO",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.2.sp,
                                color = Color.White
                            )
                            Text(
                                text = "Etapa oculta",
                                fontSize = 12.sp,
                                color = Color(0xFF9CA3AF)
                            )
                        }
                    }
                }

                "DESBLOQUEANDO" -> {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 18.dp, vertical = 20.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFFFFD54F),
                            modifier = Modifier.size(22.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.LockOpen,
                            contentDescription = "Desbloqueando",
                            tint = Color(0xFFFFD54F),
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Text(
                                text = "¡DESBLOQUEANDO!",
                                fontSize = 16.sp,
                                fontWeight = FontWeight.ExtraBold,
                                letterSpacing = 1.sp,
                                color = Color(0xFFFFD54F)
                            )
                            Text(
                                text = "Revelando nueva etapa...",
                                fontSize = 12.sp,
                                color = Color.White.copy(alpha = 0.85f)
                            )
                        }
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = Color(0xFFFFD54F),
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }

                else -> {
                    val completada = leccion.estado == EstadoLeccion.COMPLETADA
                    val icon = if (completada) Icons.Default.Check else Icons.Default.PlayArrow

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(colorPrincipal.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = null,
                                tint = colorPrincipal,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(16.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Text(
                                    text = "${leccion.numero}. ${leccion.titulo}",
                                    fontSize = 18.sp,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier.weight(1f, fill = false)
                                )
                                if (completada) {
                                    Surface(
                                        shape = RoundedCornerShape(50),
                                        color = Color(0xFFE8F5E9)
                                    ) {
                                        Text(
                                            text = "Completada ✓",
                                            fontSize = 11.sp,
                                            fontWeight = FontWeight.Bold,
                                            color = Color(0xFF2E7D32),
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 2.dp)
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = leccion.descripcion,
                                fontSize = 14.sp,
                                color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.65f)
                            )
                        }
                        Icon(
                            imageVector = Icons.Default.ChevronRight,
                            contentDescription = null,
                            tint = Color.LightGray,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
        }
    }
}