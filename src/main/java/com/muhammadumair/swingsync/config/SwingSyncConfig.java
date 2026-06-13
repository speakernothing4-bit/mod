package com.muhammadumair.swingsync.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

/**
 * Configuration manager for SwingSync.
 * Handles loading, saving, and providing access to user settings.
 */
public class SwingSyncConfig {
    private static final Logger LOGGER = LoggerFactory.getLogger("SwingSync");
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_DIR = Paths.get("config");
    private static final Path CONFIG_FILE = CONFIG_DIR.resolve("swingsync.json");

    private static SwingSyncConfigData data = new SwingSyncConfigData();

    /**
     * Initialize the configuration system.
     */
    public static void init() {
        try {
            Files.createDirectories(CONFIG_DIR);
            load();
        } catch (IOException e) {
            LOGGER.warn("Failed to initialize config directory, using defaults", e);
        }
    }

    /**
     * Load configuration from file, or use defaults if file doesn't exist.
     */
    public static void load() {
        if (Files.exists(CONFIG_FILE)) {
            try (FileReader reader = new FileReader(CONFIG_FILE.toFile())) {
                data = GSON.fromJson(reader, SwingSyncConfigData.class);
                if (data == null) {
                    data = new SwingSyncConfigData();
                }
                LOGGER.info("Config loaded from {}", CONFIG_FILE);
            } catch (IOException e) {
                LOGGER.warn("Failed to load config, using defaults", e);
                data = new SwingSyncConfigData();
            }
        } else {
            data = new SwingSyncConfigData();
            save();
        }
    }

    /**
     * Save the current configuration to file.
     */
    public static void save() {
        try {
            Files.createDirectories(CONFIG_DIR);
            try (FileWriter writer = new FileWriter(CONFIG_FILE.toFile())) {
                GSON.toJson(data, writer);
                LOGGER.info("Config saved to {}", CONFIG_FILE);
            }
        } catch (IOException e) {
            LOGGER.error("Failed to save config", e);
        }
    }

    // ===== Configuration Access Methods =====

    /**
     * Check if the mod is enabled.
     */
    public static boolean isEnabled() {
        return data.enabled;
    }

    /**
     * Set the enabled state of the mod.
     */
    public static void setEnabled(boolean enabled) {
        data.enabled = enabled;
        save();
    }

    /**
     * Get the width of the cooldown bar in pixels.
     */
    public static int getBarWidth() {
        return Math.max(40, Math.min(200, data.barWidth));
    }

    /**
     * Set the width of the cooldown bar.
     */
    public static void setBarWidth(int width) {
        data.barWidth = Math.max(40, Math.min(200, width));
        save();
    }

    /**
     * Get the height of the cooldown bar in pixels.
     */
    public static int getBarHeight() {
        return Math.max(4, Math.min(20, data.barHeight));
    }

    /**
     * Set the height of the cooldown bar.
     */
    public static void setBarHeight(int height) {
        data.barHeight = Math.max(4, Math.min(20, height));
        save();
    }

    /**
     * Get the horizontal offset from the center position.
     */
    public static int getXOffset() {
        return Math.max(-500, Math.min(500, data.xOffset));
    }

    /**
     * Set the horizontal offset.
     */
    public static void setXOffset(int offset) {
        data.xOffset = Math.max(-500, Math.min(500, offset));
        save();
    }

    /**
     * Get the vertical offset from the default hotbar position.
     */
    public static int getYOffset() {
        return Math.max(-300, Math.min(300, data.yOffset));
    }

    /**
     * Set the vertical offset.
     */
    public static void setYOffset(int offset) {
        data.yOffset = Math.max(-300, Math.min(300, offset));
        save();
    }

    /**
     * Check if the bar should only show when holding a weapon.
     */
    public static boolean shouldShowOnlyWeapons() {
        return data.showOnlyWeapons;
    }

    /**
     * Set whether to show the bar only when holding weapons.
     */
    public static void setShowOnlyWeapons(boolean showOnly) {
        data.showOnlyWeapons = showOnly;
        save();
    }

    /**
     * Check if the ready flash effect is enabled.
     */
    public static boolean isReadyFlashEnabled() {
        return data.readyFlash;
    }

    /**
     * Set whether the ready flash effect is enabled.
     */
    public static void setReadyFlashEnabled(boolean enabled) {
        data.readyFlash = enabled;
        save();
    }

    /**
     * Check if the bar should render as segments.
     */
    public static boolean shouldShowSegments() {
        return data.showSegments;
    }

    /**
     * Set whether to show the bar as segments.
     */
    public static void setShowSegments(boolean show) {
        data.showSegments = show;
        save();
    }

    /**
     * Get the current configuration data object.
     */
    public static SwingSyncConfigData getData() {
        return data;
    }

    /**
     * Set the configuration data object.
     */
    public static void setData(SwingSyncConfigData newData) {
        data = newData;
        save();
    }
}
