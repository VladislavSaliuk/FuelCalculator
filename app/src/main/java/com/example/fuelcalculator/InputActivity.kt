package com.example.fuelcalculator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class InputActivity : AppCompatActivity() {

    private lateinit var hValueInput: EditText

    private lateinit var cValueInput: EditText

    private lateinit var sValueInput: EditText

    private lateinit var nValueInput: EditText

    private lateinit var oValueInput: EditText

    private lateinit var wValueInput: EditText

    private lateinit var aValueInput: EditText

    private lateinit var calculateButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.input_activity)

        hValueInput = findViewById(R.id.hValueInput)
        cValueInput = findViewById(R.id.cValueInput)
        sValueInput = findViewById(R.id.sValueInput)
        nValueInput = findViewById(R.id.nValueInput)
        oValueInput = findViewById(R.id.oValueInput)
        wValueInput = findViewById(R.id.wValueInput)
        aValueInput = findViewById(R.id.aValueInput)
        calculateButton = findViewById(R.id.calculateButton)

        calculateButton.setOnClickListener {
            val hValue = hValueInput.text.toString().toDoubleOrNull() ?: 0.0
            val cValue = cValueInput.text.toString().toDoubleOrNull() ?: 0.0
            val sValue = sValueInput.text.toString().toDoubleOrNull() ?: 0.0
            val nValue = nValueInput.text.toString().toDoubleOrNull() ?: 0.0
            val oValue = oValueInput.text.toString().toDoubleOrNull() ?: 0.0
            val wValue = wValueInput.text.toString().toDoubleOrNull() ?: 0.0
            val aValue = aValueInput.text.toString().toDoubleOrNull() ?: 0.0

            val intent = Intent(this, ResultActivity::class.java).apply {
                putExtra("hValue", hValue)
                putExtra("cValue", cValue)
                putExtra("sValue", sValue)
                putExtra("nValue", nValue)
                putExtra("oValue", oValue)
                putExtra("wValue", wValue)
                putExtra("aValue", aValue)
            }

            startActivity(intent)
        }
    }

}