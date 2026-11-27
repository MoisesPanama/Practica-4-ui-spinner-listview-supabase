package com.uteq.software.practicasupabase.data

import com.uteq.software.practicasupabase.BuildConfig
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest
import io.github.jan.supabase.serializer.KotlinXSerializer
import kotlinx.serialization.json.Json

object SupabaseManager {
    val client = createSupabaseClient(
        supabaseUrl = BuildConfig.SUPABASE_URL,
        supabaseKey = BuildConfig.SUPABASE_KEY
    ) {
        // Ignora columnas extra de PostgreSQL (p. ej. created_at) al decodificar
        defaultSerializer = KotlinXSerializer(Json { ignoreUnknownKeys = true })
        install(Postgrest)
    }
}
