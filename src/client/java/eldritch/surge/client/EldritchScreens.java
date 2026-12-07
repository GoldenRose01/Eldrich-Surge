package eldritch.surge.client;

import eldritch.surge.block.EldritchBlocks;
import eldritch.surge.menu.EldritchMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public final class EldritchScreens {
    private EldritchScreens() { }
    public static void initialize() {
        MenuScreens.register(EldritchMenus.ADVANCED_ENCHANTING_MENU, AdvancedEnchantmentScreen::new);
        MenuScreens.register(EldritchMenus.FUSION_ALTAR_MENU, FusionAltarScreen::new);
        BlockEntityRenderers.register(EldritchBlocks.FUSION_ALTAR_BLOCK_ENTITY, FusionAltarRenderer::new);
    }
}
