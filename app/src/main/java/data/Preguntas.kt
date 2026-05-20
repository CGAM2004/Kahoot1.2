package com.example.kahoot12.data

import com.example.kahoot12.model.Quiz
import com.example.kahoot12.model.pregunta

object Preguntas {

    var quizSeleccionado = 0

    var listaQuiz = mutableListOf(

        Quiz(

            "Quiz General",

            mutableListOf(

                pregunta(
                    "¿Capital de México?",
                    listOf(
                        "Guadalajara",
                        "Monterrey",
                        "Ciudad de México",
                        "Puebla"
                    ),
                    2
                ),

                pregunta(
                    "¿Cuánto es 2+2?",
                    listOf(
                        "3",
                        "4",
                        "5",
                        "6"
                    ),
                    1
                )

            )
        )
    )
}