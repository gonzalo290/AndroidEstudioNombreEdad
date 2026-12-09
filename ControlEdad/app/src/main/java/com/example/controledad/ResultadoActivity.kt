package com.example.controldeedad

import android.content.ActivityNotFoundException
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class ResultadoActivity : AppCompatActivity() {

    companion object {
        const val EXTRA_NOMBRE = "extra_nombre"
        const val EXTRA_EDAD = "extra_edad"
        const val TAG = "CicloVida"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)
        Log.d(TAG, "ResultadoActivity: onCreate")

        val txtBienvenida = findViewById<TextView>(R.id.txtBienvenida)
        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val btnVolver = findViewById<Button>(R.id.btnVolver)
        val btnCompartir = findViewById<Button>(R.id.btnCompartir)

        // Los datos llegan en el Intent y siguen ahí aunque se gire el móvil
        val nombre = intent.getStringExtra(EXTRA_NOMBRE) ?: ""
        val edad = intent.getIntExtra(EXTRA_EDAD, 0)

        txtBienvenida.text = getString(R.string.bienvenida, nombre)

        when {
            edad < 18 -> txtResultado.text = getString(R.string.mensaje_menor)
            edad == 18 -> txtResultado.text = getString(R.string.mensaje_justo)
            else -> txtResultado.text = getString(R.string.mensaje_mayor)
        }

        btnVolver.setOnClickListener {
            finish()
        }

        btnCompartir.setOnClickListener {
            val mensaje = when {
                edad < 18 -> getString(R.string.compartir_menor, nombre)
                edad == 18 -> getString(R.string.compartir_justo, nombre)
                else -> getString(R.string.compartir_mayor, nombre)
            }

            val enviar = Intent(Intent.ACTION_SEND)
            enviar.type = "text/plain"
            enviar.putExtra(Intent.EXTRA_TEXT, mensaje)

            try {
                startActivity(Intent.createChooser(enviar, getString(R.string.titulo_selector)))
            } catch (e: ActivityNotFoundException) {
                Toast.makeText(this, R.string.toast_sin_app_compartir, Toast.LENGTH_SHORT).show()
            }
        }
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "ResultadoActivity: onStart")
    }

    override fun onResume() {
        super.onResume()
        Log.d(TAG, "ResultadoActivity: onResume")
    }

    override fun onPause() {
        super.onPause()
        Log.d(TAG, "ResultadoActivity: onPause")
    }

    override fun onStop() {
        super.onStop()
        Log.d(TAG, "ResultadoActivity: onStop")
    }

    override fun onRestart() {
        super.onRestart()
        Log.d(TAG, "ResultadoActivity: onRestart")
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "ResultadoActivity: onDestroy")
    }
}
