package cl.duoc.mpazpro

import android.graphics.Color as ColorAndroid
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density
import cl.duoc.mpazpro.nativo.LectorAccesible
import cl.duoc.mpazpro.nativo.LocalFiltroMiopia
import cl.duoc.mpazpro.nativo.LocalLectorAccesible
import cl.duoc.mpazpro.nativo.LocalTocaYEscucha
import cl.duoc.mpazpro.nativo.LocalVozLoquendo
import cl.duoc.mpazpro.ui.ajustes.AjustesRepositorio
import cl.duoc.mpazpro.ui.ajustes.generarColorSchemeInclusivo
import cl.duoc.mpazpro.ui.navigation.AppNavHost
import cl.duoc.mpazpro.ui.theme.MpazProTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.light(ColorAndroid.TRANSPARENT, ColorAndroid.TRANSPARENT),
            navigationBarStyle = SystemBarStyle.light(ColorAndroid.TRANSPARENT, ColorAndroid.TRANSPARENT)
        )
        val repositorio = (application as MpazApplication).repositorio
        setContent {
            val ajustesRepositorio = remember { AjustesRepositorio(applicationContext) }
            val estadoAjustes by ajustesRepositorio.estado.collectAsState()
            val densidadActual = LocalDensity.current
            val lectorAccesible = remember { LectorAccesible(applicationContext) }

            DisposableEffect(Unit) {
                onDispose { lectorAccesible.liberar() }
            }

            // Saludo automático al ingresar a la app si está activado
            LaunchedEffect(Unit) {
                if (estadoAjustes.audioAlIngresar) {
                    lectorAccesible.hablar(
                        texto = "Bienvenido a la aplicación de la Escuela Marcela Paz. El comando de audio está activo. Toca una vez cualquier elemento para saber qué es.",
                        estiloLoquendo = estadoAjustes.vozEstiloLoquendo
                    )
                }
            }

            MpazProTheme {
                CompositionLocalProvider(
                    LocalDensity provides Density(
                        density = densidadActual.density,
                        fontScale = densidadActual.fontScale * estadoAjustes.escalaTextoEfectiva
                    ),
                    LocalLectorAccesible provides lectorAccesible,
                    LocalTocaYEscucha provides estadoAjustes.tocaYEscucha,
                    LocalVozLoquendo provides estadoAjustes.vozEstiloLoquendo,
                    LocalFiltroMiopia provides estadoAjustes.filtroMiopia
                ) {
                    MaterialTheme(
                        colorScheme = generarColorSchemeInclusivo(estadoAjustes),
                        typography = MaterialTheme.typography
                    ) {
                        Box(
                            Modifier
                                .fillMaxSize()
                                .background(MaterialTheme.colorScheme.background)
                                .safeDrawingPadding()
                        ) {
                            AppNavHost(repositorio, ajustesRepositorio)
                        }
                    }
                }
            }
        }
    }
}