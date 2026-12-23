package net.axolotl.client;

import net.fabricmc.api.ClientModInitializer;

public final class AxolotlClient implements ClientModInitializer {
    public static final String MOD_ID = "axolotlclient";

    @Override
    public void onInitializeClient() {
        System.out.println("[Axolotl Client] Client-Mod erfolgreich initialisiert!");
    }
}
