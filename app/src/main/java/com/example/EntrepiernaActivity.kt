package com.example

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.SeekBar
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.proyectobicicleta.R

class EntrepiernaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_entrepierna) // Establece el layout específico para medidas de entrepierna

        // Ajuste de márgenes para evitar que el contenido se solape con las barras del sistema (notch, barras de estado y navegación)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val bars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom)
            insets
        }

        // Inicialización de los elementos de la interfaz de usuario desde el layout
        val seekBar = findViewById<SeekBar>(R.id.seekBar_entrepierna)
        val tvValor = findViewById<TextView>(R.id.tvCm_entrepierna)
        val btnGuardar = findViewById<Button>(R.id.btnGuardar_entrepierna)
        val btnVolver = findViewById<Button>(R.id.btnVolverMenu)

        // Configuración del rango de valores para la medida del entrepierna (75-90 cm)
        seekBar.min = 75
        seekBar.max = 90

        // Obtención de las preferencias compartidas para persistir y recuperar datos
        val prefs = getSharedPreferences("medidas", MODE_PRIVATE)
        // Recupera el valor guardado previamente o usa 80 como valor por defecto si no existe
        val valorInicial = prefs.getInt("entrepierna", 80)

        // Configuración del estado inicial de las vistas con el valor recuperado
        seekBar.progress = valorInicial
        tvValor.text = "$valorInicial cm"

        // Listener para detectar cambios en la barra de desplazamiento
        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(sb: SeekBar?, value: Int, fromUser: Boolean) {
                // Actualiza el texto en tiempo real mientras el usuario mueve la barra
                tvValor.text = "$value cm"
            }
            override fun onStartTrackingTouch(sb: SeekBar?) {
                // No se necesita implementación específica al comenzar el arrastre
            }
            override fun onStopTrackingTouch(sb: SeekBar?) {
                // No se necesita implementación específica al comenzar el arrastre a
            }
        })

        // Guardar valor
        btnGuardar.setOnClickListener {
            prefs.edit().putInt("entrepierna", seekBar.progress).apply()
            // Cierra la actividad actual y vuelve a la anterior
            finish()
        }

        // Volver al menú
        btnVolver.setOnClickListener {
            startActivity(Intent(this, MenuActivity::class.java).apply {
                addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
            })
            // Cierra la actividad actual y vuelve a la anterior
            finish()
        }
    }
}