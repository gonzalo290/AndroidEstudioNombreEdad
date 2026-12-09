package com.example.controldeedad

import android.content.Intent
import android.content.pm.ActivityInfo
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private var comprobaciones = 0

    companion object {
        private const val CLAVE_CONTADOR = "comprobaciones"
        const val TAG = "CicloVida"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        // Forzar que al abrir la app empiece siempre en vertical (portrait)
        requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_PORTRAIT
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Desbloquear la rotación después de un breve instante para que el usuario pueda girar el teléfono
        Handler(Looper.getMainLooper()).postDelayed({
            requestedOrientation = ActivityInfo.SCREEN_ORIENTATION_UNSPECIFIED
        }, 600)

        Log.d(TAG, "MainActivity: onCreate")

        val editNombre = findViewById<EditText>(R.id.editNombre)
        val editEdad = findViewById<EditText>(R.id.editEdad)
        val txtContador = findViewById<TextView>(R.id.textContador)
        val btnComprobar = findViewById<Button>(R.id.btnComprobar)
        val btnLimpiar = findViewById<Button>(R.id.btnLimpiar)

        // Al girar el móvil se recupera el contador guardado
        if (savedInstanceState != null) {
            comprobaciones = savedInstanceState.getInt(CLAVE_CONTADOR)
        }
        txtContador.text = getString(R.string.contador, comprobaciones)

        btnComprobar.setOnClickListener {
            val nombre = editNombre.text.toString().trim()
            val edadTexto = editEdad.text.toString().trim()

            // Comprobamos que el nombre no esté vacío
            if (nombre.isEmpty()) {
                Toast.makeText(this, R.string.toast_nombre_vacio, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Convertimos la edad a número sin que la app se cierre
            val edad = edadTexto.toIntOrNull()

            // Comprobamos que la edad sea válida
            if (edad == null || edad < 1 || edad > 120) {
                Toast.makeText(this, R.string.toast_edad_invalida, Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Cada vez que se abre el resultado sube el contador
            comprobaciones++
            txtContador.text = getString(R.string.contador, comprobaciones)

            val intent = Intent(this, ResultadoActivity::class.java)
            intent.putExtra(ResultadoActivity.EXTRA_NOMBRE, nombre)
            intent.putExtra(ResultadoActivity.EXTRA_EDAD, edad)
            startActivity(intent)
        }

        // El botón Limpiar borra solo los campos, no el contador
        btnLimpiar.setOnClickListener {
            editNombre.text.clear()
            editEdad.text.clear()
        }
    }

    fun putExtra(extraNombre: Any, nombre2: String) {}

    private fun findViewById(editNombre: Int) {}

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt(CLAVE_CONTADOR, comprobaciones)
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "MainActivity: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "MainActivity: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "MainActivity: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "MainActivity: onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "MainActivity: onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "MainActivity: onDestroy")
    }
}

