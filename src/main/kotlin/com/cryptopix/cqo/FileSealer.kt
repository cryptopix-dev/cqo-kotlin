package com.cryptopix.cqo

import kotlin.math.*

object FileSealer {
    fun seal(fileHash: String): ChromaticState {
        // 1. Seed Generation (Parse Hex)
        // Use Long.parseUnsignedLong for 8 chars (32 bits) to avoid signed issues.
        val segmentA = java.lang.Long.parseUnsignedLong(fileHash.substring(0, 8), 16)
        val segmentB = java.lang.Long.parseUnsignedLong(fileHash.substring(8, 16), 16)

        // 2. Map to Spherical
        val maxInt = 4294967295.0
        val theta = (segmentA / maxInt) * PI
        val phi = (segmentB / maxInt) * (2 * PI)

        // 3. Spherical to Cartesian
        var alpha = sin(theta) * cos(phi)
        val beta = sin(theta) * sin(phi)
        val gamma = cos(theta)

        // 4. Enforce Coherence
        alpha = abs(alpha) + 0.5

        return ChromaticState(alpha, beta, gamma)
    }

    fun verify(vectorState: ChromaticState, originalHash: String): Boolean {
        val expectedState = seal(originalHash)
        
        val dot = (vectorState.c0 * expectedState.c0) +
                  (vectorState.c1 * expectedState.c1) +
                  (vectorState.c2 * expectedState.c2)
        
        return dot > 0.999
    }
}
