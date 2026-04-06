package com.liuwy.treecapitator.disassembly;

import com.liuwy.treecapitator.config.ModConfig;
import com.liuwy.treecapitator.registry.ModBlocks;
import com.liuwy.treecapitator.registry.ModMenuTypes;
import net.minecraft.core.BlockPos;
import net.minecraft.world.Container;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;

import java.util.List;

public class DisassemblyMenu extends AbstractContainerMenu {
    public static final int BUTTON_CONFIRM = 0;

    private static final int INPUT_SLOT = 0;
    private static final int PREVIEW_START = 1;
    private static final int PLAYER_START = 10;
    private static final int PLAYER_END = 46;

    private final Container input;
    private final PreviewInventory preview;
    private final ContainerLevelAccess access;
    private final Player player;

    public DisassemblyMenu(int syncId, Inventory inv, BlockPos pos) {
        super(ModMenuTypes.DISASSEMBLY, syncId);
        this.access = ContainerLevelAccess.create(inv.player.level(), pos);
        this.player = inv.player;
        this.input = new SimpleContainer(1);
        this.preview = new PreviewInventory(9);

        this.addSlot(new Slot(input, 0, 20, 33));
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                int idx = r * 3 + c;
                this.addSlot(new PreviewSlot(preview, idx, 52 + c * 18, 14 + r * 18));
            }
        }
        this.addStandardInventorySlots(inv, 8, 84);

        updatePreview();
    }

    private void updatePreview() {
        if (player.level().isClientSide() && !DisassemblyRecipeCache.isPopulated()) {
            return;
        }
        preview.startBatch();
        try {
            for (int i = 0; i < 9; i++) {
                preview.setItem(i, ItemStack.EMPTY);
            }
            if (!ModConfig.disassemblyEnabled()) {
                return;
            }
            ItemStack stack = input.getItem(INPUT_SLOT);
            if (stack.isEmpty()) {
                return;
            }
            List<ItemStack> returns = DisassemblyHelper.scaledReturns(stack, player.level().registryAccess());
            int i = 0;
            for (ItemStack s : returns) {
                if (i >= 9) {
                    break;
                }
                preview.setItem(i++, s.copy());
            }
        } finally {
            preview.endBatch();
        }
        if (!player.level().isClientSide()) {
            broadcastChanges();
        }
    }

    @Override
    public void slotsChanged(Container container) {
        super.slotsChanged(container);
        if (container == input) {
            updatePreview();
        }
    }

    @Override
    public void removed(Player player) {
        super.removed(player);
        if (!player.level().isClientSide()) {
            ItemStack left = input.getItem(INPUT_SLOT);
            if (!left.isEmpty()) {
                player.getInventory().placeItemBackInInventory(left);
                input.setItem(INPUT_SLOT, ItemStack.EMPTY);
            }
        }
    }

    @Override
    public boolean stillValid(Player player) {
        return stillValid(access, player, ModBlocks.DISASSEMBLY_TABLE);
    }

    @Override
    public boolean clickMenuButton(Player player, int id) {
        if (id == BUTTON_CONFIRM && !player.level().isClientSide()) {
            if (confirmDisassembly(player)) {
                broadcastChanges();
                return true;
            }
        }
        return false;
    }

    private boolean confirmDisassembly(Player player) {
        if (!ModConfig.disassemblyEnabled()) {
            return false;
        }
        ItemStack stack = input.getItem(INPUT_SLOT);
        if (stack.isEmpty()) {
            return false;
        }
        List<ItemStack> returns = DisassemblyHelper.scaledReturns(stack, player.level().registryAccess());
        if (returns.isEmpty()) {
            return false;
        }
        for (ItemStack out : returns) {
            player.getInventory().placeItemBackInInventory(out.copy());
        }
        input.setItem(INPUT_SLOT, ItemStack.EMPTY);
        updatePreview();
        return true;
    }

    @Override
    public ItemStack quickMoveStack(Player player, int index) {
        ItemStack result = ItemStack.EMPTY;
        Slot slot = this.slots.get(index);
        if (slot == null || !slot.hasItem()) {
            return ItemStack.EMPTY;
        }
        ItemStack stack = slot.getItem();
        result = stack.copy();
        if (index == INPUT_SLOT) {
            if (!this.moveItemStackTo(stack, PLAYER_START, PLAYER_END, true)) {
                return ItemStack.EMPTY;
            }
        } else if (index >= PLAYER_START && index < PLAYER_END) {
            if (!this.moveItemStackTo(stack, INPUT_SLOT, PREVIEW_START, false)) {
                return ItemStack.EMPTY;
            }
        } else {
            return ItemStack.EMPTY;
        }
        if (stack.isEmpty()) {
            slot.setByPlayer(ItemStack.EMPTY);
        } else {
            slot.setChanged();
        }
        return result;
    }

    /**
     * Suppresses {@link #setChanged()} while preview slots are written in a batch so the client does not run
     * {@link #broadcastChanges} per stack (avoids fighting vanilla remote slot sync).
     */
    private static final class PreviewInventory extends SimpleContainer {
        private int batchDepth;

        PreviewInventory(int size) {
            super(size);
        }

        void startBatch() {
            batchDepth++;
        }

        void endBatch() {
            if (batchDepth > 0) {
                batchDepth--;
            }
        }

        @Override
        public void setChanged() {
            if (batchDepth > 0) {
                return;
            }
            super.setChanged();
        }
    }

    private static final class PreviewSlot extends Slot {
        PreviewSlot(Container container, int slot, int x, int y) {
            super(container, slot, x, y);
        }

        @Override
        public boolean mayPickup(Player player) {
            return false;
        }

        @Override
        public boolean mayPlace(ItemStack stack) {
            return false;
        }
    }
}
