package com.example

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.proyectobicicleta.R
import kotlin.math.round

class ResultadosActivity : AppCompatActivity() {

    private val medidasPorEntrepierna: Map<Int, Medidas> = mapOf(
        75 to Medidas(5, 49, 5, 10),
        76 to Medidas(5, 49, 5, 11),
        77 to Medidas(6, 50, 6, 11),
        78 to Medidas(6, 51, 6, 12),
        79 to Medidas(6, 51, 6, 12),
        80 to Medidas(7, 52, 7, 12),
        81 to Medidas(7, 53, 7, 13),
        82 to Medidas(7, 54, 7, 13),
        83 to Medidas(7, 54, 7, 14),
        84 to Medidas(8, 55, 8, 14),
        85 to Medidas(8, 56, 8, 14),
        86 to Medidas(8, 57, 8, 14),
        87 to Medidas(9, 58, 9, 15),
        88 to Medidas(9, 59, 9, 15),
        89 to Medidas(9, 60, 9, 15),
        90 to Medidas(9, 60, 9, 16)
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultados)

        // Obtener valores guardados previamente en otras actividades
        val entrepierna = getSharedPreferences("medidas", MODE_PRIVATE)
            .getInt("entrepierna", 0)

        // Obtener referencias de vistas llamando a la funcion que las extrae
        val vistas = obtenerVistas()

        // Calcular y mostrar resultados
        if (entrepierna in medidasPorEntrepierna.keys) {
            //Si tenemos un valor valido de entrepierna imprimimos la tabla
            mostrarResultados(entrepierna, vistas)
        } else {
            //Si no tenemos un valor valido de entrepierna imprimimos error
            mostrarError(vistas)
        }
    }

    //Funcion que extrae las vistas buscando los tv por su id
    private fun obtenerVistas() = listOf(
        findViewById<TextView>(R.id.tv_alturaSillin),
        findViewById<TextView>(R.id.tv_largoCuadro),
        findViewById<TextView>(R.id.tv_retrocesoSillin),
        findViewById<TextView>(R.id.tv_sillinManillar),
        findViewById<TextView>(R.id.tv_alturaSillinTijaManillar),
        findViewById<TextView>(R.id.tv_tijaManillar)
    )

    //Calcula los resultados usando el valor de entrepierna y crea una lista con los valores a imprimir
    private fun mostrarResultados(entrepierna: Int, vistas: List<TextView>) {
        val medidas = medidasPorEntrepierna[entrepierna]!!

        val resultados = listOf(
            "${(entrepierna * 0.885).redondear(1)} cm",  // Altura sillín
            "${((entrepierna * 0.65) + 2).redondear(0)} cm",  // Largo cuadro
            "${medidas.R} cm",  // Retroceso sillín
            "${medidas.Sm} cm", // Sillín-manillar
            "${medidas.St} cm", // Altura tija manillar
            "${medidas.Tj} cm"  // Tija manillar
        )

        //Se extrae el texto original de los TextView usando .text
        //Se sustituye ese valor original/previo por un nuevo valor
        //Con .zip sustituyo automaticamente los valores de los TextView por los de una lista en una sola linea :)
        vistas.zip(resultados) { vista, valor -> vista.text = valor }
    }

    //En caso de error imprimir mensaje
    private fun mostrarError(vistas: List<TextView>) {
        vistas.forEachIndexed { index, vista ->
            vista.text = if (index < 2) "Valor fuera de rango" else "N/A"
        }
    }

    //Funcion para redondear, se usa en la funcion de Calculo
    private fun Double.redondear(decimales: Int): Double {
        val factor = Math.pow(10.0, decimales.toDouble())
        return round(this * factor) / factor
    }
}