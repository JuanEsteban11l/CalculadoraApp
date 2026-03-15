package com.example.calculadoraapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.num1)
        val num2 = findViewById<EditText>(R.id.num2)

        val btnSumar = findViewById<Button>(R.id.btnSumar)
        val btnRestar = findViewById<Button>(R.id.btnRestar)
        val btnMultiplicar = findViewById<Button>(R.id.btnMultiplicar)
        val btnDividir = findViewById<Button>(R.id.btnDividir)
        val btnLimpiar = findViewById<Button>(R.id.btnLimpiar)

        val txtResultado = findViewById<TextView>(R.id.txtResultado)

        fun obtenerNumeros(): Pair<Double, Double>? {

            val n1 = num1.text.toString()
            val n2 = num2.text.toString()

            if (n1.isEmpty() || n2.isEmpty()) {
                Toast.makeText(this, "Ingrese ambos números", Toast.LENGTH_SHORT).show()
                return null
            }

            return Pair(n1.toDouble(), n2.toDouble())
        }

        fun formatearResultado(valor: Double): String {
            return if (valor % 1.0 == 0.0) {
                valor.toInt().toString()
            } else {
                valor.toString()
            }
        }

        btnSumar.setOnClickListener {

            val nums = obtenerNumeros() ?: return@setOnClickListener

            val resultado = nums.first + nums.second

            txtResultado.text =
                getString(R.string.resultado_operacion, formatearResultado(resultado))

        }

        btnRestar.setOnClickListener {

            val nums = obtenerNumeros() ?: return@setOnClickListener

            val resultado = nums.first - nums.second

            txtResultado.text =
                getString(R.string.resultado_operacion, formatearResultado(resultado))

        }

        btnMultiplicar.setOnClickListener {

            val nums = obtenerNumeros() ?: return@setOnClickListener

            val resultado = nums.first * nums.second

            txtResultado.text =
                getString(R.string.resultado_operacion, formatearResultado(resultado))

        }

        btnDividir.setOnClickListener {

            val nums = obtenerNumeros() ?: return@setOnClickListener

            if (nums.second == 0.0) {

                txtResultado.text = getString(R.string.division_cero)

            } else {

                val resultado = nums.first / nums.second

                txtResultado.text =
                    getString(R.string.resultado_operacion, formatearResultado(resultado))
            }

        }

        btnLimpiar.setOnClickListener {

            num1.text.clear()
            num2.text.clear()

            txtResultado.text =
                getString(R.string.resultado_operacion, "0")

        }

    }

}