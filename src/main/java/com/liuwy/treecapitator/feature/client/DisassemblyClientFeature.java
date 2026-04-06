package com.liuwy.treecapitator.feature.client;

import com.liuwy.treecapitator.client.DisassemblyScreen;
import com.liuwy.treecapitator.disassembly.DisassemblyRecipeCache;
import com.liuwy.treecapitator.registry.ModMenuTypes;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.server.IntegratedServer;
import net.minecraft.world.level.Level;

/**
 * Disassembly table client component:
 * - registers screen
 * - mirrors integrated server recipes for local preview cache.
 */
public final class DisassemblyClientFeature {
    private static Level lastIntegratedRecipeLevel;

    private DisassemblyClientFeature() {
    }

    public static void initialize() {
        MenuScreens.register(ModMenuTypes.DISASSEMBLY, DisassemblyScreen::new);

        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> rebuildCacheFromIntegratedServer(client));
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> lastIntegratedRecipeLevel = null);

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            Level level = client.level;
            IntegratedServer integrated = client.getSingleplayerServer();
            if (integrated != null && level != null && level != lastIntegratedRecipeLevel) {
                lastIntegratedRecipeLevel = level;
                rebuildCacheFromIntegratedServer(client);
            }
            if (integrated == null || level == null) {
                lastIntegratedRecipeLevel = null;
            }
        });
    }

    private static void rebuildCacheFromIntegratedServer(Minecraft client) {
        IntegratedServer server = client.getSingleplayerServer();
        if (server == null) {
            return;
        }
        DisassemblyRecipeCache.rebuild(server.registryAccess(), server.getRecipeManager().getRecipes());
    }
}
