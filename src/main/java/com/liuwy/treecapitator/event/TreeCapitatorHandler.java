package com.liuwy.treecapitator.event;

import com.liuwy.treecapitator.config.ModConfig;
import com.liuwy.treecapitator.logic.SaplingMapper;
import com.liuwy.treecapitator.logic.TreeScanner;
import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import java.util.List;

public final class TreeCapitatorHandler {
    private static final int BLOCK_UPDATE_DEPTH = 512;

    private static boolean processing;

    private TreeCapitatorHandler() {
    }

    public static void register() {
        PlayerBlockBreakEvents.AFTER.register(TreeCapitatorHandler::afterBlockBreak);
    }

    private static void afterBlockBreak(Level level, Player player, BlockPos pos, BlockState state, BlockEntity blockEntity) {
        if (processing || level.isClientSide() || !(level instanceof ServerLevel serverLevel) || !(player instanceof ServerPlayer serverPlayer)) {
            return;
        }

        if (!state.is(BlockTags.LOGS)) {
            return;
        }

        ItemStack stack = serverPlayer.getMainHandItem();
        if (!(stack.getItem() instanceof AxeItem)) {
            return;
        }

        if (ModConfig.requireSneak() && !serverPlayer.isShiftKeyDown()) {
            return;
        }

        List<BlockPos> logs = TreeScanner.collectConnectedLogs(
                serverLevel,
                pos,
                ModConfig.maxBlocks(),
                ModConfig.horizontalRange(),
                ModConfig.upwardRange()
        );

        if (logs.isEmpty()) {
            return;
        }

        if (ModConfig.naturalTreesOnly() && !TreeScanner.connectedLogsTouchLeaves(serverLevel, logs)) {
            return;
        }

        processing = true;
        try {
            for (BlockPos targetPos : logs) {
                if (serverPlayer.getAbilities().instabuild) {
                    serverLevel.destroyBlock(targetPos, false, serverPlayer, BLOCK_UPDATE_DEPTH);
                } else {
                    serverLevel.destroyBlock(targetPos, true, serverPlayer, BLOCK_UPDATE_DEPTH);
                    stack = serverPlayer.getMainHandItem();
                    if (stack.isEmpty()) {
                        break;
                    }
                    stack.hurtAndBreak(1, serverPlayer, InteractionHand.MAIN_HAND);
                    stack = serverPlayer.getMainHandItem();
                    if (stack.isEmpty()) {
                        break;
                    }
                }
            }

            if (ModConfig.autoReplant()) {
                tryReplant(serverLevel, pos, state);
            }
        } finally {
            processing = false;
        }
    }

    private static void tryReplant(ServerLevel level, BlockPos stump, BlockState brokenLogState) {
        BlockState sapling = SaplingMapper.saplingForLog(brokenLogState);
        if (sapling == null || !level.getBlockState(stump).isAir()) {
            return;
        }
        if (sapling.canSurvive(level, stump)) {
            level.setBlock(stump, sapling, Block.UPDATE_ALL);
        }
    }
}
