package com.example.aplicacionkotlin

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {

    private lateinit var edtEmail: EditText
    private lateinit var edtPassword: EditText
    private lateinit var btnLogin: Button
    private lateinit var progress: ProgressBar
    private val auth: FirebaseAuth by lazy { FirebaseAuth.getInstance() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)
//  usamos la funcion findViewById   busca el nombre del elemento dentro del xml  de diseño
// el valor es guardado en la variable correspondiente
        edtEmail = findViewById(R.id.edtEmail)
        edtPassword = findViewById(R.id.edtPassword)
        btnLogin = findViewById(R.id.btnLogin)
        progress = findViewById(R.id.progress)
//  utilizamos el boton de login al realizar el click  comprueba lo siguiente:
        btnLogin.setOnClickListener {
            // guardamos los valores de los text en las variables respectivas email  y pass, convierte a string
            val email = edtEmail.text.toString().trim()
            val pass  = edtPassword.text.toString().trim()
            // comprueba si vienen vacios , email  Y pass
            if (email.isEmpty() || pass.isEmpty()) {
                // si vienen vacios muestra un mensaje para completar
                Toast.makeText(this, "Completa email y contrasena", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            progress.visibility = View.VISIBLE
            // delo contrario llama a la funcion auth metodo signIn  que es de los paquetes de google firebase
            auth.signInWithEmailAndPassword(email, pass)
                // aca si completo y comprobo el " SUCCESS"  abre la siguiente actividad llamada -> MenuActivity
                .addOnSuccessListener {
                    progress.visibility = View.GONE
                    // aca la magia de la nueva actividad
                    startActivity(Intent(this, MenuActivity::class.java))
                    finish()
                }
                // y si falla  aca
                .addOnFailureListener {
                    progress.visibility = View.GONE
                    Toast.makeText(this, "Error: ${it.message}", Toast.LENGTH_LONG).show()
                }
        }
    }
}
