package me.mubioh.daysplayed.client.hud;

import me.mubioh.daysplayed.config.DaysPlayedConfig;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.Level;

public class DaysDisplay implements HudElement {

    private static final int TEXT_PADDING_X = 5;
    private static final int TEXT_PADDING_Y = 3;

    private static final int BACKGROUND_COLOR = 0xCC000000;
    private static final int TEXT_COLOR = 0xFFFFFFFF;

    private static final long MAX_DAYS = 89477L;

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        final Minecraft client = Minecraft.getInstance();

        if (client.gui.hud.isHidden() || client.player == null || client.level == null) return;
        if (client.getDebugOverlay().showDebugScreen()) return;
        if (!DaysPlayedConfig.instance().showDaysPlayed()) return;

        final Level level = client.level;
        final long day = level.getOverworldClockTime() / 24000L;

        final Component daysText = (day > MAX_DAYS)
                ? Component.translatable("hud.days_played.too_many")
                : Component.translatable("hud.days_played", day);

        final int textWidth = client.font.width(daysText);
        final int textHeight = client.font.lineHeight;

        // Positioned below the Coordinates (scaledHeight / 10 + height + padding)
        final int y = (client.getWindow().getGuiScaledHeight() / 10) + textHeight + 6;
        final int x = 0;

        final int bgLeft = x;
        final int bgTop = y - TEXT_PADDING_Y;
        final int bgRight = x + textWidth + (TEXT_PADDING_X * 2);
        final int bgBottom = y + textHeight + TEXT_PADDING_Y;

        graphics.fill(bgLeft, bgTop, bgRight, bgBottom, BACKGROUND_COLOR);
        graphics.text(client.font, daysText, x + TEXT_PADDING_X, y, TEXT_COLOR, true);
    }
}