package com.serenebetterwinter.mod

import org.slf4j.Logger
import org.slf4j.LoggerFactory

object WinterFlags {
    const val MOD_ID: String = "serenebetterwinter"

    @JvmField
    var leafless: Boolean = false

    val LOGGER: Logger = LoggerFactory.getLogger(MOD_ID)
}
