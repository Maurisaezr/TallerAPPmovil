package com.example.aplicacionkotlin

import android.Manifest
import android.content.Intent
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices // aca para el GPS
import com.google.firebase.auth.FirebaseAuth   // paquete de firebase  autenticacion
import com.google.firebase.database.*  // aca para la db
import android.util.Log     // ACA para los buenos amigos LOG
class MenuActivity : AppCompatActivity() {

    private lateinit var fusedLocation: FusedLocationProviderClient
    private val REQ = 100
    private val db by lazy { FirebaseDatabase.getInstance() }
    private val rtdb by lazy {
        FirebaseDatabase.getInstance("https://fooddispatchapp-default-rtdb.firebaseio.com")
    }



    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        fusedLocation = LocationServices.getFusedLocationProviderClient(this)

        // llamo a las funciones
        pedirPermisosYGuardarUbicacion()
        escucharTemperatura()
        val btnCalcular = findViewById<Button>(R.id.btnCalcularDespacho)
        btnCalcular.setOnClickListener {
            println("System.out => PROBANDO BOTON CALCULAR DESPACHO ")
            //agregamos  este START ACTIVITY para no generar toda una funcion si anteriormente lo teniamos en La MAIN
            startActivity(Intent(this, MainActivity::class.java))
        }
        val btnVerDistancia = findViewById<Button>(R.id.btnVerDistancia)
        // ACA ESTE BOTON NOS DEBERIA TRAER LA DISTANCIA PERO SEGUIMOS MANTENIENDO LA DE DESTINO
        println("System.out => PROBANDO BOTON  VER DISTANCIA")


    }
//  aca pide los permisos tipica ventanita que solicita los permisos del gps y la ubicacion
    private fun pedirPermisosYGuardarUbicacion() {
        val fine = Manifest.permission.ACCESS_FINE_LOCATION
        val coarse = Manifest.permission.ACCESS_COARSE_LOCATION
        if (ActivityCompat.checkSelfPermission(this, fine) != PackageManager.PERMISSION_GRANTED ||
            ActivityCompat.checkSelfPermission(this, coarse) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, arrayOf(fine, coarse), REQ)
        } else obtenerYGuardar()
    }

    private fun obtenerYGuardar() {
        if (ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED &&
            ActivityCompat.checkSelfPermission(this, Manifest.permission.ACCESS_COARSE_LOCATION) != PackageManager.PERMISSION_GRANTED) return

        val uid = FirebaseAuth.getInstance().currentUser?.uid
        if (uid.isNullOrBlank()) {
            Toast.makeText(this, "Inicia sesión antes de guardar ubicación", Toast.LENGTH_LONG).show()
            return
        }

        fusedLocation.lastLocation.addOnSuccessListener { loc: Location? ->
            if (loc != null) {
                val ref = rtdb.getReference("ubicaciones").child(uid)
                val data = mapOf(
                    "latitud" to loc.latitude,
                    "longitud" to loc.longitude,
                    "ts" to System.currentTimeMillis()
                )
                ref.setValue(data)
                    .addOnSuccessListener {
                        Toast.makeText(this, "Ubicación guardada", Toast.LENGTH_SHORT).show()
                    }
                    .addOnFailureListener { e ->
                        Log.e("RTDB", "Error setValue ubicaciones", e)
                        Toast.makeText(this, "Error RTDB: ${e.message}", Toast.LENGTH_LONG).show()
                    }
            } else {
                Toast.makeText(this, "No se pudo obtener ubicación", Toast.LENGTH_SHORT).show()
            }
        }.addOnFailureListener { e ->
            Log.e("RTDB", "lastLocation error", e)
            Toast.makeText(this, "Error ubicación: ${e.message}", Toast.LENGTH_LONG).show()
        }
    }

    private fun escucharTemperatura() {
        val ref = db.getReference("camion/temperatura")
        ref.addValueEventListener(object : ValueEventListener {
            override fun onDataChange(s: DataSnapshot) {
                val valor = s.child("valor").getValue(Double::class.java) ?: return
                val umbral = s.child("umbral").getValue(Double::class.java) ?: -15.0
                findViewById<TextView>(R.id.txtTemp).text = "Temp: $valor °C"
                if (valor > umbral) {
                    Toast.makeText(this@MenuActivity, "ALERTA: temperatura sobre umbral!", Toast.LENGTH_LONG).show()
                }
            }
            override fun onCancelled(error: DatabaseError) {}
        })
    }

    override fun onRequestPermissionsResult(rc: Int, p: Array<out String>, r: IntArray) {
        super.onRequestPermissionsResult(rc, p, r)
        if (rc == REQ && r.all { it == PackageManager.PERMISSION_GRANTED }) obtenerYGuardar()
    }
}
