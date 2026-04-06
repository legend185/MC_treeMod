package com.liuwy.treecapitator.feature;

import com.liuwy.treecapitator.ModShared;
import com.liuwy.treecapitator.config.ModConfig;
import net.fabricmc.api.ModInitializer;

public class DisassemblyOnlyMod implements ModInitializer {
    @Override
    public void onInitialize() {
        ModConfig.load();
        DisassemblyFeature.initialize();
        ModShared.LOGGER.info("Disassembly component initialized");
    }
}
