package br.unisanta.tp01calculadora

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val edtNum1 = findViewById<EditText>(R.id.editTextNumber)
        val edtNum2 = findViewById<EditText>(R.id.editTextNumber2)
        val edtNum3 = findViewById<EditText>(R.id.editTextNumber3)
        val edtNum4 = findViewById<EditText>(R.id.editTextNumber4)

        val btSum = findViewById<Button>(R.id.btSum)
        val btSub = findViewById<Button>(R.id.btSub)
        val btMult = findViewById<Button>(R.id.btMult)
        val btDiv = findViewById<Button>(R.id.btDiv)
        val btOhm = findViewById<Button>(R.id.btOhm)

        val txtResult1 = findViewById<TextView>(R.id.textView)
        val txtResult2 = findViewById<TextView>(R.id.textView3)

        btSum.setOnClickListener {
            val valor1 = edtNum1.text.toString().toInt()
            val valor2 = edtNum2.text.toString().toInt()

            val result = valor1 + valor2

            txtResult1.text = ("A soma é $result")
        }

        btSub.setOnClickListener {
            val valor1 = edtNum1.text.toString().toInt()
            val valor2 = edtNum2.text.toString().toInt()

            val result = valor1 - valor2

            txtResult1.text = ("A subtração é $result")
        }

        btMult.setOnClickListener {
            val valor1 = edtNum1.text.toString().toInt()
            val valor2 = edtNum2.text.toString().toInt()

            val result = valor1 * valor2

            txtResult1.text = ("A soma é $result")
        }

        btDiv.setOnClickListener {
            val valor1 = edtNum1.text.toString().toInt()
            val valor2 = edtNum2.text.toString().toInt()

            val result = valor1 / valor2

            txtResult1.text = ("A soma é $result")
        }

        btOhm.setOnClickListener {
            val valor1 = edtNum3.text.toString().toInt()
            val valor2 = edtNum4.text.toString().toInt()

            val result = valor1 * valor2

            txtResult2.text = ("Tensão (V) = $result")
        }

        }
    }