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
                    listOf("Guadalajara", "Monterrey", "Ciudad de México", "Puebla"),
                    2
                ),
                pregunta(
                    "¿Cuánto es 2+2?",
                    listOf("3", "4", "5", "6"),
                    1
                ),
                // --- 15 Preguntas Nuevas ---
                pregunta(
                    "¿Cuál es el río más largo del mundo?",
                    listOf("Nilo", "Amazonas", "Misisipi", "Yangtsé"),
                    1
                ),
                pregunta(
                    "¿Qué planeta es conocido como el Planeta Rojo?",
                    listOf("Venus", "Marte", "Júpiter", "Saturno"),
                    1
                ),
                pregunta(
                    "¿Quién pintó la 'Mona Lisa'?",
                    listOf("Vincent van Gogh", "Pablo Picasso", "Leonardo da Vinci", "Miguel Ángel"),
                    2
                ),
                pregunta(
                    "¿Cuál es el océano más grande del mundo?",
                    listOf("Océano Atlántico", "Océano Índico", "Océano Ártico", "Océano Pacífico"),
                    3
                ),
                pregunta(
                    "¿En qué año comenzó la Segunda Guerra Mundial?",
                    listOf("1914", "1929", "1939", "1945"),
                    2
                ),
                pregunta(
                    "¿Qué elemento químico tiene el símbolo 'O'?",
                    listOf("Oro", "Oxígeno", "Osmio", "Olmio"),
                    1
                ),
                pregunta(
                    "¿Cuál es el país más grande del mundo por área?",
                    listOf("Canadá", "China", "Estados Unidos", "Rusia"),
                    3
                ),
                pregunta(
                    "¿Qué idioma tiene más hablantes nativos en el mundo?",
                    listOf("Inglés", "Español", "Chino Mandarín", "Hindi"),
                    2
                ),
                pregunta(
                    "¿Cuántos huesos tiene el cuerpo humano adulto?",
                    listOf("206", "300", "150", "212"),
                    0
                ),
                pregunta(
                    "¿Cuál es el animal terrestre más rápido del mundo?",
                    listOf("Leopardo", "Guepardo (Chita)", "Antílope", "León"),
                    1
                ),
                pregunta(
                    "¿Qué país ganó el Mundial de Fútbol de la FIFA en 2022?",
                    listOf("Francia", "Brasil", "Alemania", "Argentina"),
                    3
                ),
                pregunta(
                    "¿Cuál es el tercer planeta desde el Sol?",
                    listOf("Mercurio", "Venus", "Tierra", "Marte"),
                    2
                ),
                pregunta(
                    "¿Quién escribió 'Don Quijote de la Mancha'?",
                    listOf("Gabriel García Márquez", "Miguel de Cervantes", "Federico García Lorca", "William Shakespeare"),
                    1
                ),
                pregunta(
                    "¿Cuál es el metal más caro del mundo?",
                    listOf("Oro", "Platino", "Rodio", "Paladio"),
                    2
                ),
                pregunta(
                    "¿Qué instrumento musical tiene 88 teclas?",
                    listOf("Guitarra", "Piano", "Acordeón", "Órgano"),
                    1
                )
            )
        )
    )
}