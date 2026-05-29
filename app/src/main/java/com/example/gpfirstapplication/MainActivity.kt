package com.example.gpfirstapplication

import android.app.Activity
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.Spinner
import android.widget.TextView

/*
Lucas Justiniano
3.4 Performance Assessment
Concert Ticket Mobile App
*/

class MainActivity : Activity() {

    private val events = arrayOf(
        "Pop Music Festival - $49.99 per ticket",
        "Jazz Music Festival - $45.99 per ticket",
        "Country Music Festival - $42.99 per ticket"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val spnEvents = findViewById<Spinner>(R.id.spnEvents)
        val edtTickets = findViewById<EditText>(R.id.edtTickets)
        val btnCalculate = findViewById<Button>(R.id.btnCalculate)
        val txtTotal = findViewById<TextView>(R.id.txtTotal)

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, events)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spnEvents.adapter = adapter

        btnCalculate.setOnClickListener {
            val ticketText = edtTickets.text.toString()

            if (ticketText.isEmpty()) {
                txtTotal.text = "Please enter the number of tickets."
                return@setOnClickListener
            }

            val ticketCount = ticketText.toInt()
            val selectedEvent = spnEvents.selectedItem.toString()

            val ticketPrice = when {
                selectedEvent.contains("Pop") -> 49.99
                selectedEvent.contains("Jazz") -> 45.99
                selectedEvent.contains("Country") -> 42.99
                else -> 0.0
            }

            val totalCost = ticketCount * ticketPrice
            txtTotal.text = "Total Cost: $${String.format("%.2f", totalCost)}"
        }
    }
}
