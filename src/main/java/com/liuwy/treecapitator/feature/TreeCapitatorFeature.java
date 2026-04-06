package com.liuwy.treecapitator.feature;

import com.liuwy.treecapitator.event.TreeCapitatorHandler;

public final class TreeCapitatorFeature {
    private TreeCapitatorFeature() {
    }

    public static void initialize() {
        TreeCapitatorHandler.register();
    }
}
