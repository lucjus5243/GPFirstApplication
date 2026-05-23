/*
Name: Lucas Justiniano
Date: May 23, 2026
Assignment: 2.4 Performance Assessment - Temperature Conversion App
Description: This app converts Fahrenheit to Celsius and Celsius to Fahrenheit.
*/

package com.example.gpfirstapplication

import android.app.Activity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var temperatureInput: EditText
    private lateinit var resultText: TextView
    private lateinit var fahrenheitButton: Button
    private lateinit var celsiusButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        temperatureInput = findViewById(R.id.temperatureInput)
        resultText = findViewById(R.id.resultText)
        fahrenheitButton = findViewById(R.id.fahrenheitButton)
        celsiusButton = findViewById(R.id.celsiusButton)

        fahrenheitButton.setOnClickListener {
            convertFahrenheitToCelsius()
        }

        celsiusButton.setOnClickListener {
            convertCelsiusToFahrenheit()
        }
    }

    private fun convertFahrenheitToCelsius() {
        val input = temperatureInput.text.toString()

        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter a temperature value.", Toast.LENGTH_SHORT).show()
            return
        }

        val fahrenheit = input.toDoubleOrNull()

        if (fahrenheit == null) {
            Toast.makeText(this, "Please enter a valid number.", Toast.LENGTH_SHORT).show()
            return
        }

        if (fahrenheit < -100 || fahrenheit > 250) {
            Toast.makeText(this, "Fahrenheit must be between -100 and 250.", Toast.LENGTH_SHORT).show()
            return
        }

        val celsius = (fahrenheit - 32) * 5 / 9
        resultText.text = String.format("%.2f °F = %.2f °C", fahrenheit, celsius)
    }

    private fun convertCelsiusToFahrenheit() {
        val input = temperatureInput.text.toString()

        if (input.isEmpty()) {
            Toast.makeText(this, "Please enter a temperature value.", Toast.LENGTH_SHORT).show()
            return
        }

        val celsius = input.toDoubleOrNull()

        if (celsius == null) {
            Toast.makeText(this, "Please enter a valid number.", Toast.LENGTH_SHORT).show()
            return
        }

        if (celsius < -75 || celsius > 125) {
            Toast.makeText(this, "Celsius must be between -75 and 125.", Toast.LENGTH_SHORT).show()
            return
        }

        val fahrenheit = (celsius * 9 / 5) + 32
        resultText.text = String.format("%.2f °C = %.2f °F", celsius, fahrenheit)
    }
}