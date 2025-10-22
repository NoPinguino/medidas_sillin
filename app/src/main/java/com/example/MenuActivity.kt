package com.example

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageButton
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectobicicleta.R

class MenuActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        //Boton de borrado de datos
        val btnBorrarResultados = findViewById<Button>(R.id.btnBorrarResultados)
        btnBorrarResultados.setOnClickListener {
            borrarTodosLosDatos()
        }

        // --- Botones que abren las actividades de medidas ---
        val botones = listOf(
            R.id.imgBtn_entrepierna to EntrepiernaActivity::class.java,
            R.id.imgBtn_tronco to TroncoActivity::class.java,
            R.id.imgBtn_muslo to MusloActivity::class.java,
            R.id.imgBtn_pierna to PiernaActivity::class.java,
            R.id.imgBtn_brazo to BrazoActivity::class.java,
            R.id.imgBtn_antebrazo to AntebrazoActivity::class.java
        )

        botones.forEach { (id, clase) ->
            findViewById<ImageButton>(id).setOnClickListener {
                val intent = Intent(this, clase)
                startActivity(intent)
            }
        }

        // --- Botón para ver resultados ---
        findViewById<Button>(R.id.btnResultados).setOnClickListener {
            startActivity(Intent(this, ResultadosActivity::class.java))
        }

        // --- Mostrar las medidas guardadas al iniciar ---
        mostrarMedidasGuardadas()
    }

    //Funcion que borra los datos guardados
    private fun borrarTodosLosDatos() {
        val prefs = getSharedPreferences("medidas", MODE_PRIVATE)
        val editor = prefs.edit()

        // Borrar todas las preferencias guardadas
        editor.clear()
        editor.apply()

        // Opcional: Mostrar un mensaje de confirmación
        Toast.makeText(this, "Datos borrados correctamente", Toast.LENGTH_SHORT).show()

        // Opcional: Recargar la actividad para reflejar cambios
        recreate()
    }

    override fun onResume() {
        super.onResume()
        mostrarMedidasGuardadas()
    }

    private fun mostrarMedidasGuardadas() {
        val prefs = getSharedPreferences("medidas", MODE_PRIVATE)

        val medidas = mapOf(
            R.id.menu_valueEntrepierna to prefs.getInt("entrepierna", 0),
            R.id.menu_valueTronco to prefs.getInt("tronco", 0),
            R.id.menu_valueMuslo to prefs.getInt("muslo", 0),
            R.id.menu_valuePierna to prefs.getInt("pierna", 0),
            R.id.menu_valueBrazo to prefs.getInt("brazo", 0),
            R.id.menu_valueAntebrazo to prefs.getInt("antebrazo", 0)
        )

        medidas.forEach { (id, valor) ->
            val tv = findViewById<TextView>(id)
            tv.text = if (valor == 0) "—" else "$valor cm"
        }
    }
}
