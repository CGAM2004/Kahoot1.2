package com.example.kahoot12

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        val btnJugar =
            findViewById<Button>(R.id.btnJugar)

        val btnCrear =
            findViewById<Button>(R.id.btnCrear)

        btnJugar.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    JuegoActivity::class.java
                )
            )
        }

        btnCrear.setOnClickListener {

            startActivity(
                Intent(
                    this,
                    CrearPreguntaActivity::class.java
                )
            )
        }
    }
}