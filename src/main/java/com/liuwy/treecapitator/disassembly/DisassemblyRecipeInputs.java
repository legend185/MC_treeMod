package com.liuwy.treecapitator.disassembly;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingInput;

import java.util.List;

public final class DisassemblyRecipeInputs {
    private static final CraftingInput EMPTY_3X3 = CraftingInput.of(3, 3, List.of(
            ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY,
            ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY,
            ItemStack.EMPTY, ItemStack.EMPTY, ItemStack.EMPTY
    ));

    private DisassemblyRecipeInputs() {
    }

    public static CraftingInput empty3x3() {
        return EMPTY_3X3;
    }
}
