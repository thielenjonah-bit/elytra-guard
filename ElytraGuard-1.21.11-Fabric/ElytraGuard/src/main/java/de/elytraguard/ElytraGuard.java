package de.elytraguard;

import net.fabricmc.api.ModInitializer;

public final class ElytraGuard implements ModInitializer {
    public static final String MOD_ID = "elytraguard";

    @Override
    public void onInitialize() {
        GuardConfig.load();
    }
}
