package com.liuwy.treecapitator.feature.client;

import net.fabricmc.api.ClientModInitializer;

public class DisassemblyOnlyClientMod implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DisassemblyClientFeature.initialize();
    }
}
