package com.liuwy.treecapitator.feature;

import com.liuwy.treecapitator.ModShared;
import com.liuwy.treecapitator.config.ModConfig;
import net.fabricmc.api.ModInitializer;

public class FarmingOnlyMod implements ModInitializer {
    @Override
    public void onInitialize() {
        ModConfig.load();
        MassFarmingFeature.initialize();
        ModShared.LOGGER.info("Mass farming component initialized");
    }
}
