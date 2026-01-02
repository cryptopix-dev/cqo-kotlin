package com.cryptopix.cqo

import kotlin.math.*
import kotlin.random.Random

object Axis {
    const val COHERENCE = "Cr0"
    const val ENTANGLEMENT = "Cr1"
    const val DECOHERENCE = "Cr2"
}

class ChromaticState(alpha: Double = 1.0, beta: Double = 0.0, gamma: Double = 0.0) {
    var vector = doubleArrayOf(alpha, beta, gamma)

    init {
        normalize()
    }

    val c0: Double get() = vector[0]
    val c1: Double get() = vector[1]
    val c2: Double get() = vector[2]

    fun normalize() {
        val mag = sqrt(vector[0].pow(2) + vector[1].pow(2) + vector[2].pow(2))
        if (mag == 0.0) {
            vector = doubleArrayOf(1.0, 0.0, 0.0)
        } else {
            vector[0] /= mag
            vector[1] /= mag
            vector[2] /= mag
        }
    }

    fun evolve(delta: Double) {
        val theta = delta * 0.5
        val c0 = vector[0]
        val c1 = vector[1]

        val nextC0 = c0 * cos(theta) - c1 * sin(theta)
        val nextC1 = c0 * sin(theta) + c1 * cos(theta)

        vector[0] = nextC0
        vector[1] = nextC1
        normalize()
    }

    fun interact(shearIntensity: Double = 0.1): Double {
        val phi = shearIntensity
        val c0 = vector[0]
        val c2 = vector[2]

        val nextC0 = c0 * cos(phi) - c2 * sin(phi)
        val nextC2 = c0 * sin(phi) + c2 * cos(phi)

        vector[0] = nextC0
        vector[2] = nextC2
        normalize()

        return calculateShear()
    }

    fun calculateShear(): Double {
        return abs(vector[2])
    }

    fun measure(): String {
        val r = Random.nextDouble()
        val p0 = vector[0].pow(2)
        val p1 = vector[1].pow(2)

        return if (r < p0) {
            vector = doubleArrayOf(1.0, 0.0, 0.0)
            Axis.COHERENCE
        } else if (r < p0 + p1) {
            vector = doubleArrayOf(0.0, 1.0, 0.0)
            Axis.ENTANGLEMENT
        } else {
            vector = doubleArrayOf(0.0, 0.0, 1.0)
            Axis.DECOHERENCE
        }
    }
}
