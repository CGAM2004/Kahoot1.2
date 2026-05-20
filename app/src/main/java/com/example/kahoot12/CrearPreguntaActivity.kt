package com.example.kahoot12

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import com.example.kahoot12.data.Preguntas
import com.example.kahoot12.model.Quiz
import com.example.kahoot12.model.pregunta

class CrearPreguntaActivity : AppCompatActivity() {

    var contador = 1

    var quizNuevo =
        Quiz(
            "Mi Quiz",
            mutableListOf()
        )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(
            R.layout.activity_crear_pregunta
        )

        val txtContador =
            findViewById<TextView>(R.id.txtContador)

        val etPregunta =
            findViewById<EditText>(R.id.etPregunta)

        val et1 =
            findViewById<EditText>(R.id.et1)

        val et2 =
            findViewById<EditText>(R.id.et2)

        val et3 =
            findViewById<EditText>(R.id.et3)

        val et4 =
            findViewById<EditText>(R.id.et4)

        val etCorrecta =
            findViewById<EditText>(R.id.etCorrecta)

        val btnAgregar =
            findViewById<Button>(R.id.btnAgregar)

        val btnComenzar =
            findViewById<Button>(R.id.btnComenzar)

        btnAgregar.setOnClickListener {

            if(
                etPregunta.text.isEmpty() ||
                et1.text.isEmpty() ||
                et2.text.isEmpty() ||
                et3.text.isEmpty() ||
                et4.text.isEmpty() ||
                etCorrecta.text.isEmpty()
            ){

                Toast.makeText(
                    this,
                    "Completa todos los campos",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val correcta =
                etCorrecta.text
                    .toString()
                    .toInt() - 1

            if(correcta !in 0..3){

                Toast.makeText(
                    this,
                    "La respuesta correcta debe ser del 1 al 4",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            val nuevaPregunta = pregunta(

                etPregunta.text.toString(),

                listOf(
                    et1.text.toString(),
                    et2.text.toString(),
                    et3.text.toString(),
                    et4.text.toString()
                ),

                correcta
            )

            quizNuevo.preguntas.add(
                nuevaPregunta
            )

            contador++

            txtContador.text =
                "Pregunta $contador"

            etPregunta.text.clear()
            et1.text.clear()
            et2.text.clear()
            et3.text.clear()
            et4.text.clear()
            etCorrecta.text.clear()

            Toast.makeText(
                this,
                "Pregunta agregada",
                Toast.LENGTH_SHORT
            ).show()
        }

        btnComenzar.setOnClickListener {

            if(quizNuevo.preguntas.isEmpty()){

                Toast.makeText(
                    this,
                    "Agrega al menos una pregunta",
                    Toast.LENGTH_SHORT
                ).show()

                return@setOnClickListener
            }

            Preguntas.listaQuiz.add(
                quizNuevo
            )

            Preguntas.quizSeleccionado =
                Preguntas.listaQuiz.size - 1

            startActivity(
                Intent(
                    this,
                    JuegoActivity::class.java
                )
            )

            finish()
        }

    }
}