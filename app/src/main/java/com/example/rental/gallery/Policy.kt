package com.example.rental.gallery

import com.facesdk.facerecognitionsdk.kit.FaceLimits

/**
 * Car rental handover: the numbers that decide what counts as a pass.
 * These are starting points. Tune them on photos from the devices you will really use.
 */
object Policy {
    const val MATCH = 0.82f
    const val LIVENESS = 0.55f
    const val COOLDOWN_SEC = 12
    const val MAX_FAILS = 3
    const val FRAME_GAP_MS = 600L
    const val NOUN = "driver"
    const val ID_LABEL = "booking ref"

    val limits = FaceLimits(match = MATCH, liveness = LIVENESS)
}
