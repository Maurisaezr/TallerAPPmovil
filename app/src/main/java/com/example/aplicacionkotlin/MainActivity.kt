package com.example.aplicacionkotlin
import android.widget.Toast
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.aplicacionkotlin.utils.calcularDespacho
import com.example.aplicacionkotlin.utils.calcularDistanciaGrados
class MainActivity : AppCompatActivity() {

    companion object {
        private const val TAG = "APP_DEBUG"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Usa UI clásica (Views)
        setContentView(R.layout.activity_main)

        // Referencias UI
        val edtMonto = findViewById<EditText>(R.id.edtMonto)
        val edtKm = findViewById<EditText>(R.id.edtKm)
        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        val edtAngulo = findViewById<EditText>(R.id.edtAngulo)
        val btnDistancia = findViewById<Button>(R.id.btnDistancia)
        val txtRadianes = findViewById<TextView>(R.id.txtRadianes)


        // Botón: calcular despacho
        btnCalcular.setOnClickListener {
            val total = edtMonto.text.toString().toDoubleOrNull()
            val km = edtKm.text.toString().toIntOrNull()

            if (total == null || km == null) {
                txtResultado.text = "Resultado: ingresa monto y km válidos."
                return@setOnClickListener
            }

            val costo = calcularDespacho(total, km)

            val mensaje = if (costo < 0) {
                "Fuera de cobertura (> 20 km)"
            } else {
                "Costo de despacho: $${"%,.0f".format(costo)}"
            }

            txtResultado.text = "Resultado: $mensaje"
            // Logcat (para el informe)
            Log.d(TAG, "calcularDespacho(total=$total, km=$km) => $costo")
            println("System.out => $mensaje") // también aparece en Logcat
        }

        // Botón: convertir a radianes
      /*  btnRadianes.setOnClickListener {
            val grados = edtAngulo.text.toString().toDoubleOrNull()
            if (grados == null) {
                Log.e(TAG, "Error de formato numérico")

                txtRadianes.text = "Radianes: ingresa un número válido."
                return@setOnClickListener
            }
            val rad = convertirRadianes(grados)
            txtRadianes.text = "Radianes: $rad"
            Log.d(TAG, "convertirRadianes($grados) = $rad")
            println("System.out => Radianes($grados) = $rad")
        }*/

        // ACA AGREGAMOS LA NUEVA LOGICA PARA CALCULAR LA DISTANCIA ORIGEN- DESTINO
        btnDistancia.setOnClickListener {
            // Coordenadas de ejemplo en grados decimales
            val plazaLat = -33.437492
            val plazaLon = -70.651062
            val piuchenLat = -33.4565    // reemplazar por coordenadas reales
            val piuchenLon = -70.5483

            // Calcular distancia en KM
            val distancia = calcularDistanciaGrados(plazaLat, plazaLon, piuchenLat, piuchenLon)

            // Mostrar en el TextView y logs
            txtRadianes.text = "Distancia: %.2f km".format(distancia)
            Log.d(TAG, "Distancia = $distancia km")
            println("System.out => Distancia = $distancia km")
        }


        val btnExcepcion = findViewById<Button>(R.id.btnExcepcionPrueba)
        btnExcepcion.setOnClickListener {
            try {
                //  Excepción intencional
                throw IllegalStateException("Excepción de prueba para Logcat")
            } catch (e: Exception) {
                Log.e("APP_DEBUG", "Se capturó la excepción de prueba", e)
                // (Opcional) feedback en pantalla:
                Toast.makeText(this, "Excepción capturada. Revisa Logcat.", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
