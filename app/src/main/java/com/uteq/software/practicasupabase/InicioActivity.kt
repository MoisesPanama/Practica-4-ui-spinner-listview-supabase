package com.uteq.software.practicasupabase

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.uteq.software.practicasupabase.utils.aplicarDisenoUteq

// Pantalla de inicio (launcher): la primera que se abre al iniciar la app
class InicioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inicio)
        aplicarDisenoUteq(findViewById(R.id.main), findViewById(R.id.encabezado), findViewById(R.id.contenido))

        findViewById<MaterialButton>(R.id.btnTema6).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
        }
        findViewById<MaterialButton>(R.id.btnPractica3).setOnClickListener {
            startActivity(Intent(this, MainActivity2::class.java))
        }
    }
}
