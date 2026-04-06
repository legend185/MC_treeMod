package com.liuwy.treecapitator.feature;

import com.liuwy.treecapitator.event.MassFarmingHandler;

public final class MassFarmingFeature {
    private MassFarmingFeature() {
    }

    public static void initialize() {
        MassFarmingHandler.register();
    }
}
