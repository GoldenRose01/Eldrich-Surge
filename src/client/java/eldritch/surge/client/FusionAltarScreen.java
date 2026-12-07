package eldritch.surge.client;

import eldritch.surge.menu.FusionAltarMenu;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;

public class FusionAltarScreen extends AbstractContainerScreen<FusionAltarMenu> {
    public FusionAltarScreen(FusionAltarMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 276, 216);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        int left = (this.width - this.imageWidth) / 2;
        int top = (this.height - this.imageHeight) / 2;
        graphics.fill(left, top, left + this.imageWidth, top + this.imageHeight, 0xCC14101C);
        graphics.outline(left, top, this.imageWidth, this.imageHeight, 0xFF7B4FD4);
        // Slot backgrounds
        graphics.fill(left + 167, top + 57, left + 185, top + 75, 0xFF2B2338);
        graphics.fill(left + 235, top + 45, left + 253, top + 63, 0xFF2B2338);
    }

    @Override
    public void extractContents(GuiGraphicsExtractor graphics, int mouseX, int mouseY, float partialTick) {
        super.extractContents(graphics, mouseX, mouseY, partialTick);
        this.extractTooltip(graphics, mouseX, mouseY);
    }
}
