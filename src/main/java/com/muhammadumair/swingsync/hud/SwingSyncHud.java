package com.muhammadumair.swingsync.hud;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.attribute.EntityAttributes;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.muhammadumair.swingsync.config.SwingSyncConfig;

/**
 * HUD renderer for the SwingSync attack cooldown bar.
 * Handles all rendering logic including the bar, segments, and flash effects.
 */
public class SwingSyncHud {
    private static final Logger LOGGER = LoggerFactory.getLogger("SwingSync");

    // ===== Color Constants (ARGB Format) =====
    private static final int COLOR_RED = 0xFFFF4444;      // 0.00 - 0.49
    private static final int COLOR_YELLOW = 0xFFFFD700;   // 0.50 - 0.79
    private static final int COLOR_GREEN = 0xFF44FF88;    // 0.80 - 1.00
    private static final int COLOR_BACKGROUND = 0x5A000000; // rgba(0,0,0,0.35)
    private static final int COLOR_FLASH = 0xFFFFFFFF;    // White flash

    // ===== Configuration Constants =====
    private static final int SEGMENT_COUNT = 10;
    private static final int SEGMENT_GAP = 1;
    private static final int PADDING = 2;
    private static final int FLASH_DURATION = 8;
    private static final int FLASH_THICKNESS = 2;

    // ===== Instance Fields =====
    private int flashFramesRemaining = 0;

    /**
     * Render the attack cooldown HUD element.
     *
     * @param drawContext The draw context for rendering
     * @param tickCounter The render tick counter for partial ticks
     */
    public void render(DrawContext drawContext, RenderTickCounter tickCounter) {
        if (!SwingSyncConfig.isEnabled()) {
            return;
        }

        MinecraftClient client = MinecraftClient.getInstance();
        PlayerEntity player = client.player;

        // Null check for main menu
        if (player == null) {
            return;
        }

        float tickDelta = tickCounter.getTickDelta(true);
        float cooldownProgress = player.getAttackCooldownProgress(tickDelta);

        // Check if should show (only weapons)
        if (SwingSyncConfig.shouldShowOnlyWeapons() && !isHoldingWeapon(player)) {
            flashFramesRemaining = 0;
            return;
        }

        int screenWidth = client.getWindow().getScaledWidth();
        int screenHeight = client.getWindow().getScaledHeight();

        int barWidth = SwingSyncConfig.getBarWidth();
        int barHeight = SwingSyncConfig.getBarHeight();
        int xOffset = SwingSyncConfig.getXOffset();
        int yOffset = SwingSyncConfig.getYOffset();

        // Default position: centered horizontally, 30px above hotbar
        int x = (screenWidth - barWidth) / 2 + xOffset;
        int y = screenHeight - 60 - barHeight + yOffset;

        // Draw background
        drawBackground(drawContext, x, y, barWidth, barHeight);

        // Draw bar or segments
        if (SwingSyncConfig.shouldShowSegments()) {
            drawSegmentedBar(drawContext, x, y, barWidth, barHeight, cooldownProgress);
        } else {
            drawSolidBar(drawContext, x, y, barWidth, barHeight, cooldownProgress);
        }

        // Handle ready flash
        if (cooldownProgress >= 1.0f && flashFramesRemaining == 0) {
            if (SwingSyncConfig.isReadyFlashEnabled()) {
                flashFramesRemaining = FLASH_DURATION;
            }
        }

        // Draw flash effect if active
        if (flashFramesRemaining > 0) {
            drawFlash(drawContext, screenWidth, screenHeight);
            flashFramesRemaining--;
        }
    }

    /**
     * Check if the player is holding a weapon (item with attack damage > 1.0).
     */
    private boolean isHoldingWeapon(PlayerEntity player) {
        ItemStack mainHand = player.getMainHandStack();
        if (mainHand.isEmpty()) {
            return false;
        }

        double attackDamage = mainHand.getAttributeValue(EntityAttributes.GENERIC_ATTACK_DAMAGE);
        return attackDamage > 1.0;
    }

    /**
     * Draw the background rectangle behind the bar.
     */
    private void drawBackground(DrawContext drawContext, int x, int y, int width, int height) {
        drawContext.fill(
            x - PADDING,
            y - PADDING,
            x + width + PADDING,
            y + height + PADDING,
            COLOR_BACKGROUND
        );
    }

    /**
     * Draw the bar as 10 equal segments separated by gaps.
     */
    private void drawSegmentedBar(DrawContext drawContext, int x, int y, int width, int height,
            float cooldownProgress) {
        int segmentWidth = (width - (SEGMENT_COUNT - 1) * SEGMENT_GAP) / SEGMENT_COUNT;
        int filledSegments = Math.round(cooldownProgress * SEGMENT_COUNT);

        for (int i = 0; i < SEGMENT_COUNT; i++) {
            int segmentX = x + i * (segmentWidth + SEGMENT_GAP);
            int color = getColorForProgress(cooldownProgress);

            // Only fill segments up to the filled count
            if (i < filledSegments) {
                drawContext.fill(segmentX, y, segmentX + segmentWidth, y + height, color);
            }
        }
    }

    /**
     * Draw the bar as one solid rectangle.
     */
    private void drawSolidBar(DrawContext drawContext, int x, int y, int width, int height,
            float cooldownProgress) {
        int filledWidth = Math.round(width * cooldownProgress);
        int color = getColorForProgress(cooldownProgress);
        drawContext.fill(x, y, x + filledWidth, y + height, color);
    }

    /**
     * Get the color based on cooldown progress.
     *
     * @param progress Cooldown progress from 0.0 to 1.0
     * @return ARGB color value
     */
    private int getColorForProgress(float progress) {
        if (progress < 0.5f) {
            return COLOR_RED;
        } else if (progress < 0.8f) {
            return COLOR_YELLOW;
        } else {
            return COLOR_GREEN;
        }
    }

    /**
     * Draw the screen-edge flash effect.
     */
    private void drawFlash(DrawContext drawContext, int screenWidth, int screenHeight) {
        // Fade alpha based on remaining frames
        float fadeAlpha = (float) flashFramesRemaining / FLASH_DURATION;
        int alpha = Math.round(255 * fadeAlpha);
        int flashColor = (alpha << 24) | 0xFFFFFF;

        // Top edge
        drawContext.fill(0, 0, screenWidth, FLASH_THICKNESS, flashColor);

        // Bottom edge
        drawContext.fill(0, screenHeight - FLASH_THICKNESS, screenWidth, screenHeight, flashColor);

        // Left edge
        drawContext.fill(0, 0, FLASH_THICKNESS, screenHeight, flashColor);

        // Right edge
        drawContext.fill(screenWidth - FLASH_THICKNESS, 0, screenWidth, screenHeight, flashColor);
    }
}
