package com.example.temperatureconverter

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val etTemp = findViewById<EditText>(R.id.etTemperature)
        val btnToF = findViewById<Button>(R.id.btnToFahrenheit)
        val btnToC = findViewById<Button>(R.id.btnToCelsius)
        val tvResult = findViewById<TextView>(R.id.tvResult)

        btnToF.setOnClickListener {
            val input = etTemp.text.toString().trim()

            if (input.isEmpty()) {
                Toast.makeText(this, "Enter temperature", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val celsius = input.toDouble()
            val fahrenheit = (celsius * 9/5) + 32

            tvResult.text = "Fahrenheit: %.2f °F".format(fahrenheit)
        }

        btnToC.setOnClickListener {
            val input = etTemp.text.toString().trim()

            if (input.isEmpty()) {
                Toast.makeText(this, "Enter temperature", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val fahrenheit = input.toDouble()
            val celsius = (fahrenheit - 32) * 5/9

            tvResult.text = "Celsius: %.2f °C".format(celsius)
        }
    }
}