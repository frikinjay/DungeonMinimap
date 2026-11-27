package com.frikinjay.dungeonminimap.api;

import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

/**
 * A pin on the minimap.
 *
 * @param id         unique within your provider
 * @param x          block x
 * @param y          block y
 * @param z          block z
 * @param icon       pin shape
 * @param color      RGB colour
 * @param label      optional name (shown in the world when {@code inWorld})
 * @param pinToEdge  keep it on the minimap's edge when it's out of range, so it points the way
 * @param inWorld    also show it as an icon in the world
 */
public record MinimapMarker(String id, double x, double y, double z, Icon icon, int color, @Nullable Component label,
                            boolean pinToEdge, boolean inWorld) {

    public static MinimapMarker of(String id, double x, double y, double z, Icon icon, int color) {
        return new MinimapMarker(id, x, y, z, icon, color, null, false, false);
    }

    public enum Icon {
        DOT,
        DIAMOND,
        OBJECTIVE,
        SQUARE,
        SKULL
    }
}
