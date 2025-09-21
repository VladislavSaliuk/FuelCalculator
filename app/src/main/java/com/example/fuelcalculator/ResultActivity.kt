package com.example.fuelcalculator

import android.annotation.SuppressLint
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.fuelcalculator.service.FuelCalculatorOperations

class ResultActivity : AppCompatActivity() {
    private lateinit var resultText: TextView

    private lateinit var calculateAgainButton: Button

    @SuppressLint("SetTextI18n")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.result_activity)

        resultText = findViewById(R.id.resultText)
        calculateAgainButton = findViewById(R.id.calculateAgainButton)

        val hValue = intent.getDoubleExtra("hValue", 0.0)
        val cValue = intent.getDoubleExtra("cValue", 0.0)
        val sValue = intent.getDoubleExtra("sValue", 0.0)
        val nValue = intent.getDoubleExtra("nValue", 0.0)
        val oValue = intent.getDoubleExtra("oValue", 0.0)
        val wValue = intent.getDoubleExtra("wValue", 0.0)
        val aValue = intent.getDoubleExtra("aValue", 0.0)

        val fuelCalculator = FuelCalculatorOperations(
            hValue = hValue,
            cValue = cValue,
            sValue = sValue,
            nValue = nValue,
            oValue = oValue,
            wValue = wValue,
            aValue = aValue
        )

        val wetToDryFactor = fuelCalculator.calculateWetToDryFactor(wValue)
        val wetToCombustibleFactor = fuelCalculator.calculateWetToCombustibleFactor(wValue, aValue)
        val compositionsOfWeightAndWetToDryFactor = fuelCalculator.calculateCompositionsOfWeightAndWetToDryFactor()
        val compositionsOfWeightAndWetToCombustibleFactor = fuelCalculator.calculateCompositionsOfWeightAndWetToCombustibleFactor()
        val lowerHeatingValueWorking = fuelCalculator.calculateLowerHeatingValue()
        val lowerHeatingValueDry = fuelCalculator.calculateLowerHeatingValueDry()
        val lowerHeatingValueCombustible = fuelCalculator.calculateLowerHeatingValueCombustible()
        val constantFuelComponentValues = fuelCalculator.getConstantFuelComponentValues()
        val compositionOfTheFuelOilWorkingMass = fuelCalculator.calculateTheCompositionOfTheFuelOilWorkingMass()
        val lowerHeatOfCombustionOfFuelOil = fuelCalculator.calculateLowerHeatOfCombustionOfFuelOil()

        resultText.text = """ 
            For fuel with the following component composition:
            H = ${hValue}%, C = ${cValue}%, S = ${sValue}%, N = ${nValue}%, O = ${oValue}%, W = ${wValue}%, A = ${aValue}%
            
            1.1. The conversion factor from working mass to dry mass is: $wetToDryFactor
            1.2. The conversion factor from working mass to combustible mass is: $wetToCombustibleFactor
            1.3. The composition of the dry mass of the fuel will be:
            H = ${compositionsOfWeightAndWetToDryFactor["H"]}%; C = ${compositionsOfWeightAndWetToDryFactor["C"]}%; S = ${compositionsOfWeightAndWetToDryFactor["S"]}%; N = ${compositionsOfWeightAndWetToDryFactor["N"]}%; O = ${compositionsOfWeightAndWetToDryFactor["O"]}%; A = ${compositionsOfWeightAndWetToDryFactor["A"]}%
            1.4. Combustible mass composition:
            H = ${compositionsOfWeightAndWetToCombustibleFactor["H"]}%; C = ${compositionsOfWeightAndWetToCombustibleFactor["C"]}%; S = ${compositionsOfWeightAndWetToCombustibleFactor["S"]}%; N = ${compositionsOfWeightAndWetToCombustibleFactor["N"]}%; O = ${compositionsOfWeightAndWetToCombustibleFactor["O"]}%
            1.5. Lower heating value for working mass: $lowerHeatingValueWorking MJ/kg
            1.6. Lower heating value for dry mass: $lowerHeatingValueDry MJ/kg
            1.7. Lower heating value for combustible mass: $lowerHeatingValueCombustible MJ/kg
            
            For the combustible mass composition of fuel oil, given the following parameters:
            H = ${constantFuelComponentValues["H"]}%; C = ${constantFuelComponentValues["C"]}%; S = ${constantFuelComponentValues["S"]}%; O = ${constantFuelComponentValues["O"]}%; V = ${constantFuelComponentValues["V"]} mg/kg; W = ${constantFuelComponentValues["W"]}%; A = ${constantFuelComponentValues["A"]}%;
            and a lower heating value of the combustible mass of fuel oil: Q = 40.40 MJ/kg
            2.1. The composition of the working mass of fuel oil will be:
            H = ${compositionOfTheFuelOilWorkingMass["H"]}%; C = ${compositionOfTheFuelOilWorkingMass["C"]}%; S = ${compositionOfTheFuelOilWorkingMass["S"]}%; O = ${compositionOfTheFuelOilWorkingMass["O"]}%;V = ${compositionOfTheFuelOilWorkingMass["V"]} mg/kg; A = ${compositionOfTheFuelOilWorkingMass["A"]}%
            2.2. The lower heating value of fuel oil for the working mass based on the given fuel component composition is: $lowerHeatOfCombustionOfFuelOil MJ/kg
            
        """.trimIndent()

        calculateAgainButton.setOnClickListener {
            val backIntent = Intent(this, InputActivity::class.java)
            startActivity(backIntent)
            finish()
        }


    }
}