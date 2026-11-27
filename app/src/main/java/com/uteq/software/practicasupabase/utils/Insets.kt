package com.uteq.software.practicasupabase.utils

import android.graphics.Color
import android.view.View
import androidx.activity.SystemBarStyle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

/**
 * Pantalla a lo ancho: la franja verde del encabezado pasa por detrás de la barra
 * de estado (iconos blancos) y el contenido respeta los márgenes del sistema.
 */
fun AppCompatActivity.aplicarDisenoUteq(raiz: View, encabezado: View, contenido: View) {
    enableEdgeToEdge(statusBarStyle = SystemBarStyle.dark(Color.TRANSPARENT))
    val dp = resources.displayMetrics.density
    val margen = (20 * dp).toInt()
    // Se guarda el padding del XML para sumarle las barras del sistema
    val encTop = encabezado.paddingTop
    val encBottom = encabezado.paddingBottom
    ViewCompat.setOnApplyWindowInsetsListener(raiz) { _, insets ->
        val barras = insets.getInsets(WindowInsetsCompat.Type.systemBars())
        encabezado.setPadding(barras.left + margen, barras.top + encTop, barras.right + margen, encBottom)
        contenido.setPadding(barras.left + margen, margen, barras.right + margen, barras.bottom + margen)
        insets
    }
}
