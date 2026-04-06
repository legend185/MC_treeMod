package com.liuwy.treecapitator.client;

import com.liuwy.treecapitator.ModShared;
import com.liuwy.treecapitator.disassembly.DisassemblyMenu;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.SpriteIconButton;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;

/**
 * Background: {@code assets/treecapitator/textures/gui/container/disassembly.png} —
 * currently a copy of the stonecutter GUI (176×166 drawn from a 256×256 sheet). Replace that file to reskin.
 */
public class DisassemblyScreen extends AbstractContainerScreen<DisassemblyMenu> {
    private static final Identifier BACKGROUND =
            Identifier.fromNamespaceAndPath(ModShared.MOD_ID, "textures/gui/container/disassembly.png");
    private static final Identifier CONFIRM_SPRITE = Identifier.withDefaultNamespace("icon/checkmark");

    public DisassemblyScreen(DisassemblyMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title);
    }

    @Override
    protected void init() {
        super.init();
        int previewBottom = 14 + 3 * 18;
        int btnW = 18;
        int btnH = 14;
        int btnX = this.leftPos + 52 + (3 * 18 - btnW) / 2;
        int btnY = this.topPos + previewBottom + 1;
        SpriteIconButton doneButton =
                SpriteIconButton.builder(
                                Component.translatable("gui.treecapitator.disassemble_done"),
                                b -> Minecraft.getInstance()
                                        .gameMode
                                        .handleInventoryButtonClick(this.menu.containerId, DisassemblyMenu.BUTTON_CONFIRM),
                                true)
                        .size(btnW, btnH)
                        .sprite(CONFIRM_SPRITE, 12, 11)
                        .withTootip()
                        .build();
        doneButton.setX(btnX);
        doneButton.setY(btnY);
        this.addRenderableWidget(doneButton);
    }

    @Override
    protected void renderBg(GuiGraphics guiGraphics, float partialTick, int mouseX, int mouseY) {
        guiGraphics.blit(
                RenderPipelines.GUI_TEXTURED,
                BACKGROUND,
                this.leftPos,
                this.topPos,
                0.0F,
                0.0F,
                this.imageWidth,
                this.imageHeight,
                256,
                256);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
        this.renderTooltip(guiGraphics, mouseX, mouseY);
    }
}
