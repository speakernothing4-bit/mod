package com.muhammadumair.swingsync;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.muhammadumair.swingsync.config.SwingSyncConfig;
import com.muhammadumair.swingsync.hud.SwingSyncHud;

/**
 * Client entrypoint for SwingSync.
 * Registers the HUD element and initializes client-side logic.
 */
public class SwingSyncClient implements ClientModInitializer {
    private static final Logger LOGGER = LoggerFactory.getLogger("SwingSync");

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing SwingSync client...");

        // Load configuration
        SwingSyncConfig.init();

        // Create HUD instance
        SwingSyncHud hud = new SwingSyncHud();

        // Register HUD element with HudElementRegistry
        HudElementRegistry.INSTANCE.addLast(
            Identifier.of(SwingSyncMod.MOD_ID, "cooldown_bar"),
            (drawContext, tickCounter) -> {
                hud.render(drawContext, tickCounter);
            }
        );

        LOGGER.info("SwingSync HUD element registered successfully.");
    }
}
