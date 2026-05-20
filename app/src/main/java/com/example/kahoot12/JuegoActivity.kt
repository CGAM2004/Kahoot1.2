package com.example.kahoot12

import android.content.Intent
import android.media.MediaPlayer
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.kahoot12.data.Preguntas

class JuegoActivity : AppCompatActivity() {

    lateinit var musica: MediaPlayer

    lateinit var txtPregunta: TextView
    lateinit var txtTiempo: TextView
    lateinit var txtPuntos: TextView

    lateinit var btn1: Button
    lateinit var btn2: Button
    lateinit var btn3: Button
    lateinit var btn4: Button

    var indicePregunta = 0
    var puntos = 0
    var tiempo = 10

    lateinit var temporizador: CountDownTimer

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_juego)

        musica = MediaPlayer.create(
            this,
            R.raw.juego_musica
        )

        musica.isLooping = true
        musica.start()

        txtPregunta = findViewById(R.id.txtPregunta)
        txtTiempo = findViewById(R.id.txtTiempo)
        txtPuntos = findViewById(R.id.txtPuntos)

        btn1 = findViewById(R.id.btn1)
        btn2 = findViewById(R.id.btn2)
        btn3 = findViewById(R.id.btn3)
        btn4 = findViewById(R.id.btn4)

        cargarPregunta()

        btn1.setOnClickListener {
            revisarRespuesta(0)
        }

        btn2.setOnClickListener {
            revisarRespuesta(1)
        }

        btn3.setOnClickListener {
            revisarRespuesta(2)
        }

        btn4.setOnClickListener {
            revisarRespuesta(3)
        }
    }

    fun cargarPregunta() {
        val quizActual = Preguntas.listaQuiz[Preguntas.quizSeleccionado]

        if (indicePregunta >= quizActual.preguntas.size) {
            terminarJuego()
            return
        }

        tiempo = 10

        val actual = quizActual.preguntas[indicePregunta]

        txtPregunta.text = actual.texto

        btn1.text = actual.opciones[0]
        btn2.text = actual.opciones[1]
        btn3.text = actual.opciones[2]
        btn4.text = actual.opciones[3]

        iniciarTemporizador()
    }

    fun iniciarTemporizador() {
        temporizador = object : CountDownTimer(10000, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                tiempo--
                txtTiempo.text = "⏱️ $tiempo"
            }

            override fun onFinish() {
                siguientePregunta()
            }
        }.start()
    }

    fun revisarRespuesta(indice: Int) {
        temporizador.cancel()

        val quizActual = Preguntas.listaQuiz[Preguntas.quizSeleccionado]
        val correcta = quizActual.preguntas[indicePregunta].respuestaCorrecta

        if (indice == correcta) {
            // 👇 AQUÍ SE AGREGO EL SONIDO CORRECTO
            val sonidoCorrecto = MediaPlayer.create(this, R.raw.correcto_sonido)
            sonidoCorrecto.start()
            sonidoCorrecto.setOnCompletionListener { it.release() }

            puntos += tiempo * 100
            txtPuntos.text = "⭐ $puntos"

            Toast.makeText(
                this,
                "✅ Correcto",
                Toast.LENGTH_SHORT
            ).show()

        } else {
            // 👇 AQUÍ SE AGREGO EL SONIDO INCORRECTO
            val sonidoIncorrecto = MediaPlayer.create(this, R.raw.incorrecto_sonido)
            sonidoIncorrecto.start()
            sonidoIncorrecto.setOnCompletionListener { it.release() }

            Toast.makeText(
                this,
                "❌ Incorrecto",
                Toast.LENGTH_SHORT
            ).show()
        }

        siguientePregunta()
    }

    fun siguientePregunta() {
        indicePregunta++
        cargarPregunta()
    }

    fun terminarJuego() {
        musica.stop()

        val intent = Intent(this, ResultadoActivity::class.java)
        intent.putExtra("PUNTOS", puntos)
        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()

        if (::temporizador.isInitialized) {
            temporizador.cancel()
        }

        if (::musica.isInitialized) {
            musica.release()
        }
    }
}