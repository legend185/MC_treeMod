package com.liuwy.treecapitator.feature;

import com.liuwy.treecapitator.ModShared;
import com.liuwy.treecapitator.config.ModConfig;
import net.fabricmc.api.ModInitializer;

public class TreeOnlyMod implements ModInitializer {
    @Override
    public void onInitialize() {
        ModConfig.load();
        TreeCapitatorFeature.initialize();
        ModShared.LOGGER.info("Tree component initialized");
    }
}
