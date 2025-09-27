package com.example.practica_05

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.Button
import android.widget.EditText
import android.widget.Toast

import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.zxing.integration.android.IntentIntegrator

class LectorActivity : AppCompatActivity() {
    private lateinit var codigo: EditText
    private lateinit var descripcion: EditText
    private lateinit var cantidad: EditText
    private lateinit var id: EditText
    private lateinit var btnescanear: Button
    private lateinit var btncapturar: Button
    private lateinit var btnlimpiar: Button
    private lateinit var btnbuscar: Button
    private lateinit var toolbar: Toolbar

    private val registrosInventario = ArrayList<Producto>()
    private val MAX_REGISTROS =10

        override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_lector)
        codigo = findViewById(R.id.edtCodigo)
        descripcion = findViewById(R.id.edtDesc)
        cantidad = findViewById(R.id.edtCant)
        id = findViewById(R.id.edtId)
        btnescanear = findViewById(R.id.btnEscaner)
        btncapturar=findViewById(R.id.btnCapturar)
        btnlimpiar=findViewById(R.id.btnLimpiar)
        btnbuscar=findViewById(R.id.btnBuscar)
            toolbar = findViewById(R.id.tbLector)
            setSupportActionBar(toolbar)
            supportActionBar?.setDisplayHomeAsUpEnabled(true)
            supportActionBar?.title = "lector de QR"

        btnescanear.setOnClickListener { escanearCodigo() }
        btncapturar.setOnClickListener { capturarDatos() }
        btnlimpiar.setOnClickListener { limpiar() }
            btnbuscar.setOnClickListener { buscarCodigo() }
    }

    private fun escanearCodigo() {

        val intentIntegrator = IntentIntegrator(this@LectorActivity)
        intentIntegrator.setDesiredBarcodeFormats(IntentIntegrator.ALL_CODE_TYPES)
        intentIntegrator.setPrompt("Lector de códigos")
        intentIntegrator.setCameraId(0)
        intentIntegrator.setBeepEnabled(true)
        intentIntegrator.setBarcodeImageEnabled(true)
        intentIntegrator.initiateScan()
    }

    override fun onActivityResult(requestCode: Int, resultCode: Int, data:
    Intent?) {
        val intentResult = IntentIntegrator.parseActivityResult(requestCode,
            resultCode, data)

        if (intentResult != null) {

            if (intentResult.contents == null) {
                Toast.makeText(this, "Lectura cancelada",
                    Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Código leído",
                    Toast.LENGTH_SHORT).show()
                codigo.setText(intentResult.contents)
            }
        } else {
            super.onActivityResult(requestCode, resultCode, data)
        }
    }
    private fun limpiar() {
        codigo.setText("")
        descripcion.setText("")
        id.setText("")
        cantidad.setText("")
        codigo.requestFocus()
    }

    private fun capturarDatos() {
        val cod = codigo.text.toString().trim()
        val desc = descripcion.text.toString().trim()
        val cant = cantidad.text.toString().trim()
        val identificador = id.text.toString().trim()

        if (cod.isEmpty() || desc.isEmpty() || cant.isEmpty() || identificador.isEmpty()) {
            Toast.makeText(this, "Debe registrar todos los datos (Código, Descripción, Cantidad e ID)", Toast.LENGTH_LONG).show()
            return
        }

        if (registrosInventario.size >= MAX_REGISTROS) {
            Toast.makeText(this, "Límite de ${MAX_REGISTROS} registros alcanzado", Toast.LENGTH_LONG).show()
            return
        }
        if (registrosInventario.any { it.codigo == cod }) {
            Toast.makeText(this, "Error: El código ya fue capturado", Toast.LENGTH_LONG).show()
            return
        }


        val nuevoRegistro = Producto(cod, desc, cant, identificador)
        registrosInventario.add(nuevoRegistro)
        Toast.makeText(this, "Datos capturados. Total: ${registrosInventario.size} registros.", Toast.LENGTH_SHORT).show()
        limpiar()
    }

    private fun buscarCodigo() {
        val codABuscar = codigo.text.toString().trim()

        if (codABuscar.isEmpty()) {
            Toast.makeText(this, "Ingrese un código para buscar.", Toast.LENGTH_SHORT).show()
            return
        }
        val resultado = registrosInventario.find { registro ->
            registro.codigo == codABuscar
        }

        if (resultado != null) {
            descripcion.setText(resultado.descripcion)
            cantidad.setText(resultado.cantidad)
            id.setText(resultado.id)
            Toast.makeText(this, "Registro encontrado.", Toast.LENGTH_SHORT).show()
        } else {
            descripcion.setText("")
            cantidad.setText("")
            id.setText("")
            Toast.makeText(this, "Código no encontrado en el inventario.", Toast.LENGTH_LONG).show()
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