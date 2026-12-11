package eldritch.surge.client;

import eldritch.surge.block.EldritchBlocks;
import eldritch.surge.menu.EldritchMenus;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;

public final class EldritchScreens {
    private EldritchScreens() { }
    public static void initialize() {
        MenuScreens.register((net.minecraft.core.WritableRegistry) net.minecraft.client.core.registries.BuiltInClientRegistries.MENU_SCREEN, EldritchMenus.ADVANCED_ENCHANTING_MENU, AdvancedEnchantmentScreen::new);
        MenuScreens.register((net.minecraft.core.WritableRegistry) net.minecraft.client.core.registries.BuiltInClientRegistries.MENU_SCREEN, EldritchMenus.FUSION_ALTAR_MENU, FusionAltarScreen::new);
        BlockEntityRenderers.register((net.minecraft.core.WritableRegistry) net.minecraft.client.core.registries.BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, EldritchBlocks.FUSION_ALTAR_BLOCK_ENTITY, FusionAltarRenderer::new);
    }
}
