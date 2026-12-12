package cl.duoc.mpazpro

import android.app.Application
import cl.duoc.mpazpro.data.UsuarioRepositorio
import cl.duoc.mpazpro.ui.ajustes.AjustesRepositorio

class MpazApplication : Application() {
    val ajustesRepositorio: AjustesRepositorio by lazy { AjustesRepositorio.getInstance(this) }
    val repositorio: UsuarioRepositorio by lazy { UsuarioRepositorio(this) }
}