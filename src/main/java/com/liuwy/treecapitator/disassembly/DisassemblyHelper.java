package com.liuwy.treecapitator.disassembly;

import net.minecraft.core.HolderLookup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class DisassemblyHelper {
    private DisassemblyHelper() {
    }

    public static double durabilityRatio(ItemStack stack) {
        if (!stack.isDamageableItem()) {
            return 1.0;
        }
        int max = stack.getMaxDamage();
        if (max <= 0) {
            return 1.0;
        }
        int damage = stack.getDamageValue();
        return (double) (max - damage) / (double) max;
    }

    public static List<ItemStack> scaledReturns(ItemStack tool, HolderLookup.Provider registries) {
        List<Ingredient> ingredients = DisassemblyRecipeCache.ingredientsFor(tool.getItem());
        if (ingredients.isEmpty()) {
            return List.of();
        }
        Map<Item, Integer> counts = new LinkedHashMap<>();
        for (Ingredient ing : ingredients) {
            if (ing.isEmpty()) {
                continue;
            }
            Item item = DisassemblyRecipeCache.representativeItem(ing, registries, tool);
            if (item == null) {
                continue;
            }
            counts.merge(item, 1, Integer::sum);
        }
        double ratio = durabilityRatio(tool);
        List<ItemStack> out = new ArrayList<>();
        for (Map.Entry<Item, Integer> entry : counts.entrySet()) {
            int amount = (int) Math.floor(entry.getValue() * ratio);
            if (amount > 0) {
                out.add(new ItemStack(entry.getKey(), amount));
            }
        }
        return out;
    }
}
