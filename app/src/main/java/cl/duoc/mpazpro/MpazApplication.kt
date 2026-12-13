package cl.duoc.mpazpro

import android.app.Application
import android.os.Handler
import android.os.Looper
import cl.duoc.mpazpro.data.UsuarioRepositorio
import cl.duoc.mpazpro.data.remote.RetrofitClient
import cl.duoc.mpazpro.ui.ajustes.AjustesRepositorio

class MpazApplication : Application() {
    val ajustesRepositorio: AjustesRepositorio by lazy { AjustesRepositorio.getInstance(this) }
    val repositorio: UsuarioRepositorio by lazy { UsuarioRepositorio(this) }

    override fun onCreate() {
        super.onCreate()
        RetrofitClient.tokenProvider = { repositorio.obtenerToken() }
        RetrofitClient.onSesionExpirada = {
            Handler(Looper.getMainLooper()).post { repositorio.cerrarSesion() }
        }
    }
}