package com.muhammadumair.swingsync.config;

/**
 * Data class for SwingSync configuration.
 * Serialized to/from JSON.
 */
public class SwingSyncConfigData {
    public boolean enabled = true;
    public int barWidth = 100;
    public int barHeight = 8;
    public int xOffset = 0;
    public int yOffset = 0;
    public boolean showOnlyWeapons = true;
    public boolean readyFlash = true;
    public boolean showSegments = true;
}
