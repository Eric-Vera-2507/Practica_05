package com.example.practica_05

import android.content.Intent
import android.graphics.Bitmap
import android.os.Bundle
import android.provider.MediaStore
import android.view.MenuItem
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast

import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts.StartActivityForResult
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FotoActivity : AppCompatActivity() {
    private lateinit var foto: ImageView
    private lateinit var btnTomar: Button
    private lateinit var toolbar: Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_foto)
        foto = findViewById(R.id.imagen)
        btnTomar = findViewById(R.id.btnCamara)
        toolbar = findViewById(R.id.tbFoto)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = "Tomar Fotos"


        btnTomar.setOnClickListener {

            val intent = Intent(MediaStore.ACTION_IMAGE_CAPTURE)
            responseLauncher.launch(intent)
        }
    }

    private val responseLauncher =
        registerForActivityResult(StartActivityForResult()){ activityResult ->
            if(activityResult.resultCode == RESULT_OK){
                Toast.makeText(this, "Fotografía tomada!!!",
                    Toast.LENGTH_SHORT).show()
                val extras = activityResult.data!!.extras
                val imgBitmap = extras!!["data"] as Bitmap?
                foto.setImageBitmap(imgBitmap)
            } else {
                Toast.makeText(this, "Proceso cancelado",
                    Toast.LENGTH_SHORT).show()
            }
        }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}