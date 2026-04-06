package com.liuwy.treecapitator.client;

import com.liuwy.treecapitator.feature.client.DisassemblyClientFeature;
import net.fabricmc.api.ClientModInitializer;

public class TreeCapitatorClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        DisassemblyClientFeature.initialize();
    }
}
