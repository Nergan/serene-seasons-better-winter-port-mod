package com.serenebetterwinter.mod

import net.minecraft.client.Minecraft
import net.neoforged.bus.api.SubscribeEvent
import net.neoforged.neoforge.client.event.ClientTickEvent
import net.neoforged.neoforge.common.NeoForge

class NeoForgeClient {
    init {
        NeoForge.EVENT_BUS.register(this)
    }

    @SubscribeEvent
    fun tick(event: ClientTickEvent.Post) {
        val level = Minecraft.getInstance().level
        WinterFlags.leafless = level != null && SeasonWatch.isLeafless(level)
    }
}
