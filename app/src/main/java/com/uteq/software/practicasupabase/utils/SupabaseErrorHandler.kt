package com.uteq.software.practicasupabase.utils

import android.content.Context
import com.google.android.material.dialog.MaterialAlertDialogBuilder
import io.github.jan.supabase.exceptions.RestException

object SupabaseErrorHandler {

    // Versión de la guía (Tema 6): errores devueltos por Supabase / PostgREST
    fun show(context: Context, e: RestException) {
        MaterialAlertDialogBuilder(context)
            .setTitle(e.error)
            .setMessage(e.description)
            .setPositiveButton("Aceptar", null)
            .show()
    }

    // Errores genéricos (sin internet, timeout, etc.)
    fun show(context: Context, error: Throwable) {
        if (error is RestException) return show(context, error)
        val detail = error.localizedMessage ?: "No se pudo completar la consulta."
        MaterialAlertDialogBuilder(context)
            .setTitle("Error de conexión")
            .setMessage(detail)
            .setPositiveButton("Aceptar", null)
            .show()
    }
}
