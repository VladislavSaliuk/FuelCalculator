package com.example.fuelcalculator.service

class FuelCalculatorOperations(
    private val hValue: Double,
    private val cValue: Double,
    private val sValue: Double,
    private val nValue: Double,
    private val oValue: Double,
    private val wValue: Double,
    private val aValue: Double
) {
    fun calculateWetToDryFactor(wValue: Double): Double = 100 / (100 - wValue)
    fun calculateWetToCombustibleFactor(wValue: Double, aValue: Double): Double = 100 / (100 - wValue - aValue)

    fun calculateCompositionsOfWeightAndWetToDryFactor() : Map<String, Double> {
        return mapOf(
            "H" to hValue * calculateWetToDryFactor(wValue),
            "C" to cValue * calculateWetToDryFactor(wValue),
            "S" to sValue * calculateWetToDryFactor(wValue),
            "N" to nValue * calculateWetToDryFactor(wValue),
            "O" to oValue * calculateWetToDryFactor(wValue),
            "W" to wValue * calculateWetToDryFactor(wValue),
            "A" to aValue * calculateWetToDryFactor(wValue)
        )
    }

    fun calculateCompositionsOfWeightAndWetToCombustibleFactor() : Map<String, Double> {
        return mapOf(
            "H" to hValue * calculateWetToCombustibleFactor(wValue, aValue),
            "C" to cValue * calculateWetToCombustibleFactor(wValue, aValue),
            "S" to sValue * calculateWetToCombustibleFactor(wValue, aValue),
            "N" to nValue * calculateWetToCombustibleFactor(wValue, aValue),
            "O" to oValue * calculateWetToCombustibleFactor(wValue, aValue),
            "W" to wValue * calculateWetToCombustibleFactor(wValue, aValue),
            "A" to aValue * calculateWetToCombustibleFactor(wValue, aValue),
        )
    }

    fun calculateLowerHeatingValue(): Double = (339 * cValue + 1030 * hValue - 108.8 * (oValue - sValue) - 25 * wValue) / 1000

    fun calculateLowerHeatingValueDry(): Double = (calculateLowerHeatingValue()  + 0.025 * wValue) * (100 / (100 - wValue))

    fun calculateLowerHeatingValueCombustible(): Double = (calculateLowerHeatingValue()  + 0.025 * wValue) * (100 / (100 - wValue - aValue))

    fun getConstantFuelComponentValues(): Map<String, Double> { 8.62
        return mapOf(
            "H" to 11.2,
            "C" to 85.5,
            "S" to 2.5,
            "O" to 0.8,
            "V" to 333.3,
            "W" to 2.00,
            "A" to 0.15,
            "Q" to 40.40
        )
    }

    fun calculateTheCompositionOfTheFuelOilWorkingMass(): Map<String, Double> {
        val components = getConstantFuelComponentValues()
        val W = components["W"] ?: 0.0
        val A = components["A"] ?: 0.0

        return mapOf(
            "H" to (components["H"] ?: 0.0) * ((100 - W - A) / 100),
            "C" to (components["C"] ?: 0.0) * ((100 - W - A) / 100),
            "S" to (components["S"] ?: 0.0) * ((100 - W - A) / 100),
            "O" to (components["O"] ?: 0.0) * ((100 - W - (A / 10)) / 100),
            "V" to (components["V"] ?: 0.0) * ((100 - W) / 100),
            "A" to (components["A"] ?: 0.0) * ((100 - W) / 100)
        )
    }

    fun calculateLowerHeatOfCombustionOfFuelOil(): Double {
        val components = getConstantFuelComponentValues()
        val W = components["W"] ?: 0.0
        val A = components["A"] ?: 0.0
        val Q = components["Q"] ?: 0.0

        return Q * ((100 - W - A) / 100) - 0.025 * W
    }

}