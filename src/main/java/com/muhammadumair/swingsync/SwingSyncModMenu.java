package com.muhammadumair.swingsync;

import com.terraformersmc.modmenu.api.ConfigScreenFactory;
import com.terraformersmc.modmenu.api.ModMenuApi;

import com.muhammadumair.swingsync.config.SwingSyncConfigScreen;

/**
 * ModMenu integration for SwingSync.
 * Provides the config screen in the Mods menu.
 */
public class SwingSyncModMenu implements ModMenuApi {
    @Override
    public ConfigScreenFactory<?> getModConfigScreenFactory() {
        return SwingSyncConfigScreen::new;
    }
}
