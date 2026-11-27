package com.frikinjay.dungeonminimap.api;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

import java.util.function.Consumer;

/**
 * Supplies minimap pins for a dimension. Asked a few times a second, on the client thread.
 */
@FunctionalInterface
public interface MarkerProvider {

    void collect(ResourceKey<Level> dimension, Consumer<MinimapMarker> out);
}
