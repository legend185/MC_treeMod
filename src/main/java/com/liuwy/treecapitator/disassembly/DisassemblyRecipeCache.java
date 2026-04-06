package com.liuwy.treecapitator.disassembly;

import com.liuwy.treecapitator.ModShared;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.ShapelessRecipe;
import net.minecraft.world.item.crafting.ShapedRecipe;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DisassemblyRecipeCache {
    private static Map<Item, List<Ingredient>> CRAFTING_BY_RESULT = Map.of();

    private DisassemblyRecipeCache() {
    }

    public static void rebuild(HolderLookup.Provider registries, Iterable<RecipeHolder<?>> recipes) {
        Map<Item, List<Ingredient>> map = new HashMap<>();
        for (RecipeHolder<?> holder : recipes) {
            if (!(holder.value() instanceof CraftingRecipe recipe)) {
                continue;
            }
            if (!(recipe instanceof ShapedRecipe || recipe instanceof ShapelessRecipe)) {
                continue;
            }
            ItemStack result = recipe.assemble(DisassemblyRecipeInputs.empty3x3(), registries);
            if (result.isEmpty() || result.getCount() != 1) {
                continue;
            }
            Item item = result.getItem();
            if (map.containsKey(item)) {
                continue;
            }
            List<Ingredient> ingredients = recipe.placementInfo().ingredients();
            if (ingredients.isEmpty()) {
                continue;
            }
            boolean hasReal = false;
            for (Ingredient ing : ingredients) {
                if (!ing.isEmpty()) {
                    hasReal = true;
                    break;
                }
            }
            if (!hasReal) {
                continue;
            }
            map.put(item, List.copyOf(ingredients));
        }
        CRAFTING_BY_RESULT = Map.copyOf(map);
        ModShared.LOGGER.info("Disassembly cache: {} craftable items with reverse ingredients", map.size());
    }

    public static boolean isPopulated() {
        return !CRAFTING_BY_RESULT.isEmpty();
    }

    public static List<Ingredient> ingredientsFor(Item item) {
        return CRAFTING_BY_RESULT.getOrDefault(item, List.of());
    }

    /**
     * Picks one {@link Item} that satisfies the ingredient. Uses {@code contextStack} (the item being disassembled) so
     * component-aware ingredients still match; if that fails, tries a stripped copy (no enchants / trim / dye, full
     * durability) before scanning all items.
     */
    public static Item representativeItem(Ingredient ingredient, HolderLookup.Provider registries, ItemStack contextStack) {
        if (ingredient.isEmpty()) {
            return null;
        }
        if (!contextStack.isEmpty()) {
            ItemStack probe = contextStack.copyWithCount(1);
            if (ingredient.test(probe)) {
                return probe.getItem();
            }
            probe = stripForIngredientMatch(probe);
            if (ingredient.test(probe)) {
                return probe.getItem();
            }
        }
        for (Item candidate : BuiltInRegistries.ITEM) {
            ItemStack probe = new ItemStack(candidate);
            if (ingredient.test(probe)) {
                return candidate;
            }
        }
        return null;
    }

    private static ItemStack stripForIngredientMatch(ItemStack stack) {
        ItemStack s = stack.copyWithCount(1);
        s.remove(DataComponents.ENCHANTMENTS);
        s.remove(DataComponents.STORED_ENCHANTMENTS);
        s.remove(DataComponents.TRIM);
        s.remove(DataComponents.DYED_COLOR);
        if (s.isDamageableItem()) {
            s.setDamageValue(0);
        }
        return s;
    }
}
