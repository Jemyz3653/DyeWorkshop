package studio.detemkur.dyeworkshop;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;

public final class DyeWorkshopClient implements ClientModInitializer {
    @Override public void onInitializeClient() {
        MenuScreens.register((net.minecraft.core.WritableRegistry<MenuScreens.ScreenConstructor<?,?>>) net.minecraft.client.core.registries.BuiltInClientRegistries.MENU_SCREEN, DyeWorkshop.MENU,SoakingScreen::new);
        BlockEntityRenderers.register((net.minecraft.core.WritableRegistry<net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider<?,?>>) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, DyeWorkshop.RACK_ENTITY,DryingRackRenderer::new);
    }
}
