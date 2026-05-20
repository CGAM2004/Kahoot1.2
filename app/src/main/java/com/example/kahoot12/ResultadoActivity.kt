package com.example.kahoot12

import android.media.MediaPlayer
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultadoActivity : AppCompatActivity() {

    // 1. Declaramos la variable para el sonido aquí arriba
    private var reproductor: MediaPlayer? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_resultado)

        val txtResultado = findViewById<TextView>(R.id.txtResultado)
        val btnVolver = findViewById<Button>(R.id.btnVolver)

        val puntos = intent.getIntExtra("PUNTOS", 0)
        txtResultado.text = "Puntuación final:\n$puntos"
        reproductor = MediaPlayer.create(this, R.raw.trofeo)

        // 3. Hacemos que suene en automático en cuanto se abre la pantalla
        reproductor?.start()

        btnVolver.setOnClickListener {
            finish()
        }
    }

    // 4. Liberamos la memoria del teléfono si el usuario se sale de la pantalla
    override fun onDestroy() {
        super.onDestroy()
        reproductor?.release()
        reproductor = null
    }
}