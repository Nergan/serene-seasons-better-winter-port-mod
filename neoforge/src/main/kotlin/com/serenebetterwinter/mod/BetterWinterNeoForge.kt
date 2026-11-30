package com.serenebetterwinter.mod

import net.neoforged.api.distmarker.Dist
import net.neoforged.fml.common.Mod
import net.neoforged.fml.loading.FMLEnvironment
import net.neoforged.fml.loading.FMLPaths

@Mod(WinterFlags.MOD_ID)
class BetterWinterNeoForge {
    init {
        WinterConfig.load(FMLPaths.CONFIGDIR.get())
        if (FMLEnvironment.dist == Dist.CLIENT) {
            Class.forName("com.serenebetterwinter.mod.NeoForgeClient").getDeclaredConstructor().newInstance()
        }
    }
}
