package com.example.practica_05

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private  lateinit var lector: Button
    private  lateinit var camara: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        lector=findViewById(R.id.btnLector)
        camara=findViewById(R.id.btnFoto)

        lector.setOnClickListener { lector() }
        camara.setOnClickListener { camara() }
    }

    fun lector() {
        val lector_act = Intent(applicationContext,
            LectorActivity::class.java)
        startActivity(lector_act)
    }
    fun camara() {
        val foto_act = Intent(applicationContext, FotoActivity::class.java)
        startActivity(foto_act)
    }
}