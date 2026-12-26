package com.example.cobblemoncompanion;

import net.fabricmc.api.ModInitializer;

public final class CobblemonCompanionMod implements ModInitializer {
    public static final String MOD_ID = "cobblemoncompanion";

    @Override
    public void onInitialize() {
        ModItems.init();
        ModCommands.init();
        ModEvents.init();
    }
}
