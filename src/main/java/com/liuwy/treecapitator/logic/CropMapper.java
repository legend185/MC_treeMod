package com.liuwy.treecapitator.logic;

import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class CropMapper {
    private CropMapper() {
    }

    public static BlockState cropStateForSeed(Item item) {
        if (item == Items.WHEAT_SEEDS) {
            return Blocks.WHEAT.defaultBlockState();
        }
        if (item == Items.BEETROOT_SEEDS) {
            return Blocks.BEETROOTS.defaultBlockState();
        }
        if (item == Items.CARROT) {
            return Blocks.CARROTS.defaultBlockState();
        }
        if (item == Items.POTATO) {
            return Blocks.POTATOES.defaultBlockState();
        }
        if (item == Items.MELON_SEEDS) {
            return Blocks.MELON_STEM.defaultBlockState();
        }
        if (item == Items.PUMPKIN_SEEDS) {
            return Blocks.PUMPKIN_STEM.defaultBlockState();
        }
        if (item == Items.TORCHFLOWER_SEEDS) {
            return Blocks.TORCHFLOWER_CROP.defaultBlockState();
        }
        if (item == Items.PITCHER_POD) {
            return Blocks.PITCHER_CROP.defaultBlockState();
        }
        return null;
    }
}
