package com.liuwy.treecapitator;

import com.liuwy.treecapitator.config.ModConfig;
import com.liuwy.treecapitator.feature.DisassemblyFeature;
import com.liuwy.treecapitator.feature.MassFarmingFeature;
import com.liuwy.treecapitator.feature.TreeCapitatorFeature;
import net.fabricmc.api.ModInitializer;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TreeCapitatorMod implements ModInitializer {
    public static final String MOD_ID = "treecapitator";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    @Override
    public void onInitialize() {
        ModConfig.load();
        TreeCapitatorFeature.initialize();
        MassFarmingFeature.initialize();
        DisassemblyFeature.initialize();
        LOGGER.info("Tree Capitator initialized (3 components)");
    }
}
