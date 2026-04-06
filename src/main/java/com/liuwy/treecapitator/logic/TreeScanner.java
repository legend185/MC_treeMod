package com.liuwy.treecapitator.logic;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.state.BlockState;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public final class TreeScanner {
    private TreeScanner() {
    }

    public static List<BlockPos> collectConnectedLogs(ServerLevel level, BlockPos origin, int maxBlocks,
                                                      int horizontalRange, int upwardRange) {
        List<BlockPos> logs = new ArrayList<>();
        Set<BlockPos> visited = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();

        for (BlockPos neighbor : neighbors(origin)) {
            if (isLog(level.getBlockState(neighbor))) {
                BlockPos immutable = neighbor.immutable();
                queue.add(immutable);
                visited.add(immutable);
            }
        }

        while (!queue.isEmpty() && logs.size() < maxBlocks) {
            BlockPos current = queue.removeFirst();
            if (!isWithinBounds(origin, current, horizontalRange, upwardRange)) {
                continue;
            }

            BlockState state = level.getBlockState(current);
            if (!isLog(state)) {
                continue;
            }

            logs.add(current);

            for (BlockPos neighbor : neighbors(current)) {
                BlockPos immutable = neighbor.immutable();
                if (visited.add(immutable)) {
                    queue.addLast(immutable);
                }
            }
        }

        return logs;
    }

    public static boolean connectedLogsTouchLeaves(ServerLevel level, List<BlockPos> logs) {
        for (BlockPos logPos : logs) {
            for (BlockPos neighbor : neighbors(logPos)) {
                if (level.getBlockState(neighbor).is(BlockTags.LEAVES)) {
                    return true;
                }
            }
        }
        return false;
    }

    private static boolean isLog(BlockState state) {
        return state.is(BlockTags.LOGS);
    }

    private static boolean isWithinBounds(BlockPos origin, BlockPos current, int horizontalRange, int upwardRange) {
        int dx = Math.abs(current.getX() - origin.getX());
        int dz = Math.abs(current.getZ() - origin.getZ());
        int dy = current.getY() - origin.getY();
        return dx <= horizontalRange && dz <= horizontalRange && dy >= -1 && dy <= upwardRange;
    }

    private static Iterable<BlockPos> neighbors(BlockPos pos) {
        List<BlockPos> result = new ArrayList<>(26);
        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    if (x == 0 && y == 0 && z == 0) {
                        continue;
                    }
                    result.add(pos.offset(x, y, z));
                }
            }
        }
        return result;
    }
}
