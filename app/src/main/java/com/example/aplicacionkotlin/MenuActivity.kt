package com.example.aplicacionkotlin

import android.Manifest
import android.content.pm.PackageManager
import android.location.Location
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.*

class MenuActivity : AppCompatActivity() {

    private lateinit var fusedLocation: FusedLocationProviderClient
    private val REQ = 100
    private val db by lazy { FirebaseDatabase.getInstance() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        fusedLocation = LocationServices.getFusedLocationProviderClient(this)

        // llamo a las funciones
        pedirPermisosYGuardarUbicacion()
        escucharTemperatura()
        val btnCalcular = findViewById<Button>(R.id.btnCalcularDespacho)
        btnCalcular.setOnClickListener {
            println("System.out => PROBANDO BOTON ")
        }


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

        fusedLocation.lastLocation.addOnSuccessListener { loc: Location? ->
            if (loc != null) {
                val uid = FirebaseAuth.getInstance().currentUser?.uid ?: return@addOnSuccessListener
                val ref = db.getReference("ubicaciones/$uid")
                ref.setValue(mapOf("latitud" to loc.latitude, "longitud" to loc.longitude, "ts" to System.currentTimeMillis()))
                Toast.makeText(this, "Ubicacion guardada", Toast.LENGTH_SHORT).show()
            }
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
