package com.liuwy.treecapitator.logic;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

public final class SaplingMapper {
    private SaplingMapper() {
    }

    public static BlockState saplingForLog(BlockState logState) {
        Block block = logState.getBlock();
        if (isOakLike(block)) {
            return Blocks.OAK_SAPLING.defaultBlockState();
        }
        if (isSpruceLike(block)) {
            return Blocks.SPRUCE_SAPLING.defaultBlockState();
        }
        if (isBirchLike(block)) {
            return Blocks.BIRCH_SAPLING.defaultBlockState();
        }
        if (isJungleLike(block)) {
            return Blocks.JUNGLE_SAPLING.defaultBlockState();
        }
        if (isAcaciaLike(block)) {
            return Blocks.ACACIA_SAPLING.defaultBlockState();
        }
        if (isDarkOakLike(block)) {
            return Blocks.DARK_OAK_SAPLING.defaultBlockState();
        }
        if (isCherryLike(block)) {
            return Blocks.CHERRY_SAPLING.defaultBlockState();
        }
        if (isMangroveLike(block)) {
            return Blocks.MANGROVE_PROPAGULE.defaultBlockState();
        }
        if (isPaleOakLike(block)) {
            return Blocks.PALE_OAK_SAPLING.defaultBlockState();
        }
        return null;
    }

    private static boolean isOakLike(Block b) {
        return b == Blocks.OAK_LOG || b == Blocks.STRIPPED_OAK_LOG || b == Blocks.OAK_WOOD || b == Blocks.STRIPPED_OAK_WOOD;
    }

    private static boolean isSpruceLike(Block b) {
        return b == Blocks.SPRUCE_LOG || b == Blocks.STRIPPED_SPRUCE_LOG || b == Blocks.SPRUCE_WOOD || b == Blocks.STRIPPED_SPRUCE_WOOD;
    }

    private static boolean isBirchLike(Block b) {
        return b == Blocks.BIRCH_LOG || b == Blocks.STRIPPED_BIRCH_LOG || b == Blocks.BIRCH_WOOD || b == Blocks.STRIPPED_BIRCH_WOOD;
    }

    private static boolean isJungleLike(Block b) {
        return b == Blocks.JUNGLE_LOG || b == Blocks.STRIPPED_JUNGLE_LOG || b == Blocks.JUNGLE_WOOD || b == Blocks.STRIPPED_JUNGLE_WOOD;
    }

    private static boolean isAcaciaLike(Block b) {
        return b == Blocks.ACACIA_LOG || b == Blocks.STRIPPED_ACACIA_LOG || b == Blocks.ACACIA_WOOD || b == Blocks.STRIPPED_ACACIA_WOOD;
    }

    private static boolean isDarkOakLike(Block b) {
        return b == Blocks.DARK_OAK_LOG || b == Blocks.STRIPPED_DARK_OAK_LOG || b == Blocks.DARK_OAK_WOOD || b == Blocks.STRIPPED_DARK_OAK_WOOD;
    }

    private static boolean isCherryLike(Block b) {
        return b == Blocks.CHERRY_LOG || b == Blocks.STRIPPED_CHERRY_LOG || b == Blocks.CHERRY_WOOD || b == Blocks.STRIPPED_CHERRY_WOOD;
    }

    private static boolean isMangroveLike(Block b) {
        return b == Blocks.MANGROVE_LOG || b == Blocks.STRIPPED_MANGROVE_LOG || b == Blocks.MANGROVE_WOOD || b == Blocks.STRIPPED_MANGROVE_WOOD;
    }

    private static boolean isPaleOakLike(Block b) {
        return b == Blocks.PALE_OAK_LOG || b == Blocks.STRIPPED_PALE_OAK_LOG || b == Blocks.PALE_OAK_WOOD || b == Blocks.STRIPPED_PALE_OAK_WOOD;
    }
}
