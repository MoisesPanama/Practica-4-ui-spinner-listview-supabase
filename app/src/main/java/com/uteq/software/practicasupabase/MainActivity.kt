package com.uteq.software.practicasupabase

import android.os.Bundle
import android.widget.ImageView
import android.widget.ListView
import android.widget.SimpleAdapter
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.lifecycleScope
import com.bumptech.glide.Glide
import com.google.android.material.textfield.MaterialAutoCompleteTextView
import com.uteq.software.practicasupabase.data.SupabaseManager
import com.uteq.software.practicasupabase.models.Alumno
import com.uteq.software.practicasupabase.models.Materia
import com.uteq.software.practicasupabase.utils.SupabaseErrorHandler
import io.github.jan.supabase.exceptions.RestException
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Order
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val pad = (20 * resources.displayMetrics.density).toInt()
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(bars.left + pad, bars.top + pad, bars.right + pad, bars.bottom + pad)
            insets
        }

        // Selector de nivel: position empieza en 0, el nivel 1 es position + 1
        val listaNiveles = findViewById<MaterialAutoCompleteTextView>(R.id.listaNiveles)
        listaNiveles.setOnItemClickListener { _, _, position, _ ->
            cargarMaterias(position + 1)
        }

        // ListView de alumnos con encabezado y evento de selección
        val lvAlumnos = findViewById<ListView>(R.id.lvAlumnos)
        val header = layoutInflater.inflate(R.layout.ly_header, lvAlumnos, false)
        lvAlumnos.addHeaderView(header, null, false)

        lvAlumnos.setOnItemClickListener { parent, _, position, _ ->
            val alumno = parent.getItemAtPosition(position) as? Map<*, *>
                ?: return@setOnItemClickListener
            Toast.makeText(
                this,
                "Item seleccionado: ${alumno["nombres"]}",
                Toast.LENGTH_SHORT
            ).show()
        }

        cargarAlumnos()
    }

    // Consulta de materias en curso: si se cambia de nivel rápido, se cancela la
    // anterior para que no aparezcan materias de otro nivel.
    private var consultaMaterias: Job? = null

    private fun cargarMaterias(nivel: Int) {
        consultaMaterias?.cancel()
        consultaMaterias = lifecycleScope.launch {
            val selector = findViewById<MaterialAutoCompleteTextView>(R.id.listaMaterias)
            selector.setText("")
            selector.setSimpleItems(emptyArray<String>())
            try {
                val materias = SupabaseManager.client.from("materias")
                    .select {
                        filter { eq("nivel", nivel) }
                        order("nombre", Order.ASCENDING)
                    }
                    .decodeList<Materia>()

                selector.setSimpleItems(
                    materias.map { it.nombre.orEmpty() }.toTypedArray()
                )
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            }
        }
    }

    private fun cargarAlumnos() {
        lifecycleScope.launch {
            try {
                val alumnos = SupabaseManager.client.from("alumnos")
                    .select { order("nombres", Order.ASCENDING) }
                    .decodeList<Alumno>()

                val datos = alumnos.map {
                    mapOf(
                        "id" to it.id,
                        "nombres" to it.nombres.orEmpty(),
                        "correo" to it.correo.orEmpty(),
                        "telefono" to it.telefono.orEmpty(),
                        "foto" to it.foto.orEmpty()
                    )
                }

                val adapter = SimpleAdapter(
                    this@MainActivity, datos, R.layout.item_alumno,
                    arrayOf("nombres", "correo", "telefono", "foto"),
                    intArrayOf(R.id.txtNombre, R.id.txtCorreo, R.id.txtTelefono, R.id.imgFoto)
                )
                // SimpleAdapter no sabe cargar imágenes desde una URL:
                // el ViewBinder se encarga solo del ImageView y usa Glide.
                adapter.viewBinder = SimpleAdapter.ViewBinder { view, data, _ ->
                    if (view is ImageView) {
                        Glide.with(view)
                            .load(data as? String)
                            .placeholder(R.drawable.ic_persona)
                            .error(R.drawable.ic_persona)
                            .circleCrop()
                            .into(view)
                        true
                    } else {
                        false
                    }
                }
                findViewById<ListView>(R.id.lvAlumnos).adapter = adapter
            } catch (e: RestException) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            } catch (e: CancellationException) {
                throw e
            } catch (e: Exception) {
                SupabaseErrorHandler.show(this@MainActivity, e)
            }
        }
    }
}
