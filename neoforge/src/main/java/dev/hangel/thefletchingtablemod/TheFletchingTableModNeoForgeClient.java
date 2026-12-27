package dev.hangel.thefletchingtablemod;

import dev.hangel.thefletchingtablemod.screen.FletchingTableBlockScreen;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.registries.DependentDeferredRegister;

@Mod(value = Constants.MOD_ID, dist = Dist.CLIENT)
public class TheFletchingTableModNeoForgeClient {

    // 26.4: menu screens live in a client registry (RegisterMenuScreensEvent was removed).
    private static final DependentDeferredRegister.MenuScreen MENU_SCREENS =
            DependentDeferredRegister.createMenuScreens(Constants.MOD_ID);

    static {
        MENU_SCREENS.registerScreen(TheFletchingTableModNeoForge.FLETCHING_TABLE_MENU, FletchingTableBlockScreen::new);
    }

    public TheFletchingTableModNeoForgeClient(IEventBus modEventBus) {
        MENU_SCREENS.register(modEventBus);
    }
}
