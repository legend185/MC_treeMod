package com.liuwy.treecapitator.feature;

import com.liuwy.treecapitator.disassembly.DisassemblyRecipeCache;
import com.liuwy.treecapitator.registry.ModBlocks;
import com.liuwy.treecapitator.registry.ModMenuTypes;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

public final class DisassemblyFeature {
    private DisassemblyFeature() {
    }

    public static void initialize() {
        ModBlocks.register();
        ModMenuTypes.register();
        ServerLifecycleEvents.SERVER_STARTED.register(server ->
                DisassemblyRecipeCache.rebuild(server.registryAccess(), server.getRecipeManager().getRecipes()));
    }
}
