package com.liuwy.treecapitator.registry;

import com.liuwy.treecapitator.ModShared;
import com.liuwy.treecapitator.disassembly.DisassemblyMenu;
import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

public final class ModMenuTypes {
    public static final ExtendedScreenHandlerType<DisassemblyMenu, BlockPos> DISASSEMBLY = Registry.register(
            BuiltInRegistries.MENU,
            Identifier.fromNamespaceAndPath(ModShared.MOD_ID, "disassembly"),
            new ExtendedScreenHandlerType<>(DisassemblyMenu::new, BlockPos.STREAM_CODEC));

    private ModMenuTypes() {
    }

    public static void register() {
    }
}
