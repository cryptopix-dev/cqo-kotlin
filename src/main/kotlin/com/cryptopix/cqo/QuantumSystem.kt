package com.cryptopix.cqo

import kotlin.math.abs

class QuantumSystem(val id: String) {
    val chi = ChromaticState(1.0, 0.0, 0.0)
    var entangledPartner: QuantumSystem? = null

    fun entangle(otherSystem: QuantumSystem) {
        this.entangledPartner = otherSystem
        otherSystem.entangledPartner = this

        val bellVal = 0.70710678
        this.chi.vector = doubleArrayOf(bellVal, bellVal, 0.0)
        otherSystem.chi.vector = doubleArrayOf(bellVal, bellVal, 0.0)

        this.chi.normalize()
        otherSystem.chi.normalize()
    }

    fun checkCorrelation(): Double {
        val partner = entangledPartner ?: return 0.0

        val dot = (this.chi.vector[0] * partner.chi.vector[0]) +
                  (this.chi.vector[1] * partner.chi.vector[1]) +
                  (this.chi.vector[2] * partner.chi.vector[2])
        
        return abs(dot)
    }
}
