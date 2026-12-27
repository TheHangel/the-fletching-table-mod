package dev.hangel.thefletchingtablemod;

import dev.hangel.thefletchingtablemod.registry.ModRegistry;
import dev.hangel.thefletchingtablemod.screen.FletchingTableBlockScreen;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;

public class TheFletchingTableModFabricClient implements ClientModInitializer {

    @Override
    @SuppressWarnings("unchecked")
    public void onInitializeClient() {
        // 26.4: menu screens live in a client registry.
        MenuScreens.register(
                (WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN,
                ModRegistry.FLETCHING_TABLE_MENU,
                FletchingTableBlockScreen::new);
    }
}
