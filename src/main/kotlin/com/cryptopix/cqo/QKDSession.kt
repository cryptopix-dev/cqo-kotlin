package com.cryptopix.cqo

import kotlin.random.Random

data class QKDResult(val success: Boolean, val key: String, val isSecure: Boolean)

class QKDSession(val alice: QuantumSystem, val bob: QuantumSystem) {
    val keyBuffer = ArrayList<Int>()
    var isSecure = true

    fun negotiateKey(bitLength: Int = 128): QKDResult {
        keyBuffer.clear()
        var attempts = 0
        val maxAttempts = bitLength * 10

        while (keyBuffer.size < bitLength && attempts < maxAttempts) {
            attempts++
            
            // 1. Preparation
            val bit = if (Random.nextBoolean()) 1 else 0
            val basis = if (Random.nextBoolean()) "RECT" else "DIAG"
            
            alice.chi.normalize()
            if (basis == "RECT") {
                alice.chi.vector = if (bit == 0) doubleArrayOf(1.0, 0.0, 0.0) else doubleArrayOf(0.0, 1.0, 0.0)
            } else {
                val bell = 0.70710678
                alice.chi.vector = if (bit == 0) doubleArrayOf(bell, bell, 0.0) else doubleArrayOf(bell, -bell, 0.0)
            }

            // 2. Noise Check
            if (alice.chi.calculateShear() > 0.1) {
                isSecure = false
                continue
            }

            // 3. Measurement
            val bobBasis = if (Random.nextBoolean()) "RECT" else "DIAG"
            
            if (basis == bobBasis) {
                keyBuffer.add(bit)
            }
        }

        return QKDResult(
            keyBuffer.size == bitLength,
            keyBuffer.joinToString(""),
            isSecure
        )
    }
}
