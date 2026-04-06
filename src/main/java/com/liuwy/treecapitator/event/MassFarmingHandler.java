package com.liuwy.treecapitator.event;

import com.liuwy.treecapitator.config.ModConfig;
import com.liuwy.treecapitator.logic.CropMapper;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

public final class MassFarmingHandler {
    private MassFarmingHandler() {
    }

    public static void register() {
        UseBlockCallback.EVENT.register(MassFarmingHandler::onUseBlock);
    }

    private static InteractionResult onUseBlock(Player player, Level level, InteractionHand hand, BlockHitResult hitResult) {
        if (level.isClientSide() || !ModConfig.massFarmingEnabled()) {
            return InteractionResult.PASS;
        }

        if (!(level instanceof ServerLevel serverLevel) || !(player instanceof ServerPlayer serverPlayer)) {
            return InteractionResult.PASS;
        }

        if (ModConfig.requireSneak() && !serverPlayer.isShiftKeyDown()) {
            return InteractionResult.PASS;
        }

        BlockPos farmlandPos = hitResult.getBlockPos();
        BlockState ground = serverLevel.getBlockState(farmlandPos);
        if (!ground.is(Blocks.FARMLAND)) {
            return InteractionResult.PASS;
        }

        ItemStack stack = serverPlayer.getItemInHand(hand);
        if (stack.isEmpty()) {
            return InteractionResult.PASS;
        }

        BlockState cropState = CropMapper.cropStateForSeed(stack.getItem());
        if (cropState == null) {
            return InteractionResult.PASS;
        }

        int radius = ModConfig.massFarmRadius();
        int planted = 0;
        boolean creative = serverPlayer.getAbilities().instabuild;

        planting:
        for (int dx = -radius; dx <= radius; dx++) {
            for (int dz = -radius; dz <= radius; dz++) {
                if (!creative) {
                    stack = serverPlayer.getItemInHand(hand);
                    if (stack.isEmpty()) {
                        break planting;
                    }
                }
                BlockPos fp = farmlandPos.offset(dx, 0, dz);
                if (!serverLevel.getBlockState(fp).is(Blocks.FARMLAND)) {
                    continue;
                }
                BlockPos above = fp.above();
                if (!serverLevel.getBlockState(above).isAir()) {
                    continue;
                }
                if (!cropState.canSurvive(serverLevel, above)) {
                    continue;
                }
                serverLevel.setBlock(above, cropState, Block.UPDATE_ALL);
                planted++;
                if (!creative) {
                    stack.shrink(1);
                }
            }
        }

        if (planted > 0) {
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}
