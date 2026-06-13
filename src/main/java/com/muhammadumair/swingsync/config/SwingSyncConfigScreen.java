package com.muhammadumair.swingsync.config;

import me.shedaniel.clothconfig2.api.ConfigBuilder;
import me.shedaniel.clothconfig2.api.ConfigCategory;
import me.shedaniel.clothconfig2.api.ConfigEntryBuilder;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

/**
 * Cloth Config screen for SwingSync configuration.
 * Provides a GUI for users to adjust mod settings.
 */
public class SwingSyncConfigScreen {
    /**
     * Create and return the config screen.
     */
    public static Screen getConfigScreen(Screen parent) {
        ConfigBuilder builder = ConfigBuilder.create()
            .setParentScreen(parent)
            .setTitle(Text.literal("SwingSync Settings"))
            .setSavingRunnable(SwingSyncConfig::save);

        ConfigCategory general = builder.getOrCreateCategory(Text.literal("General"));
        ConfigEntryBuilder entryBuilder = builder.getEntryBuilder();

        // Enabled toggle
        general.addEntry(
            entryBuilder.startBooleanToggle(
                Text.literal("Enabled"),
                SwingSyncConfig.isEnabled()
            )
            .setDefaultValue(true)
            .setSaveConsumer(SwingSyncConfig::setEnabled)
            .setTooltip(Text.literal("Enable or disable the SwingSync mod"))
            .build()
        );

        // Bar Width
        general.addEntry(
            entryBuilder.startIntSlider(
                Text.literal("Bar Width"),
                SwingSyncConfig.getBarWidth(),
                40,
                200
            )
            .setDefaultValue(100)
            .setSaveConsumer(SwingSyncConfig::setBarWidth)
            .setTooltip(Text.literal("Width of the cooldown bar in pixels (40-200)"))
            .build()
        );

        // Bar Height
        general.addEntry(
            entryBuilder.startIntSlider(
                Text.literal("Bar Height"),
                SwingSyncConfig.getBarHeight(),
                4,
                20
            )
            .setDefaultValue(8)
            .setSaveConsumer(SwingSyncConfig::setBarHeight)
            .setTooltip(Text.literal("Height of the cooldown bar in pixels (4-20)"))
            .build()
        );

        // X Offset
        general.addEntry(
            entryBuilder.startIntSlider(
                Text.literal("Horizontal Offset"),
                SwingSyncConfig.getXOffset(),
                -500,
                500
            )
            .setDefaultValue(0)
            .setSaveConsumer(SwingSyncConfig::setXOffset)
            .setTooltip(Text.literal("Horizontal offset from center (-500 to 500)"))
            .build()
        );

        // Y Offset
        general.addEntry(
            entryBuilder.startIntSlider(
                Text.literal("Vertical Offset"),
                SwingSyncConfig.getYOffset(),
                -300,
                300
            )
            .setDefaultValue(0)
            .setSaveConsumer(SwingSyncConfig::setYOffset)
            .setTooltip(Text.literal("Vertical offset from hotbar (-300 to 300)"))
            .build()
        );

        ConfigCategory visual = builder.getOrCreateCategory(Text.literal("Visual"));

        // Show Only Weapons
        visual.addEntry(
            entryBuilder.startBooleanToggle(
                Text.literal("Show Only When Holding Weapons"),
                SwingSyncConfig.shouldShowOnlyWeapons()
            )
            .setDefaultValue(true)
            .setSaveConsumer(SwingSyncConfig::setShowOnlyWeapons)
            .setTooltip(Text.literal("Hide the bar when not holding a weapon"))
            .build()
        );

        // Ready Flash
        visual.addEntry(
            entryBuilder.startBooleanToggle(
                Text.literal("Ready Flash Effect"),
                SwingSyncConfig.isReadyFlashEnabled()
            )
            .setDefaultValue(true)
            .setSaveConsumer(SwingSyncConfig::setReadyFlashEnabled)
            .setTooltip(Text.literal("Flash screen edges when attack is fully charged"))
            .build()
        );

        // Show Segments
        visual.addEntry(
            entryBuilder.startBooleanToggle(
                Text.literal("Show Segments"),
                SwingSyncConfig.shouldShowSegments()
            )
            .setDefaultValue(true)
            .setSaveConsumer(SwingSyncConfig::setShowSegments)
            .setTooltip(Text.literal("Render bar as 10 segments (false = solid bar)"))
            .build()
        );

        return builder.build();
    }
}
