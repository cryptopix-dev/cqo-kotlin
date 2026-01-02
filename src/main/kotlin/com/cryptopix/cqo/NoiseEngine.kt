package com.cryptopix.cqo

class NoiseEngine(seed: Double = 0.5) {
    private var x = seed

    fun drift(): Double {
        val r = 3.99
        x = r * x * (1 - x)
        return x * 0.1
    }
}
