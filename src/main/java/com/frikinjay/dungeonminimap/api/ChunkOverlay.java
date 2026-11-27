package com.frikinjay.dungeonminimap.api;

import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.Level;

/**
 * Colours whole chunks on the minimap, such as claims or zones. The minimap bakes overlays into its terrain texture,
 * so they turn and clip with the map for free; bump {@link #revision()} whenever your data changes and the affected
 * area is repainted.
 * <pre>{@code
 * DungeonMinimapApi.addOverlay("mymod:zones", new ChunkOverlay() {
 *     public int revision() { return Zones.revision(); }
 *     public int fill(ResourceKey<Level> dim, int cx, int cz) { return Zones.at(dim, cx, cz) == null ? 0 : 0x403070FF; }
 *     public int border(ResourceKey<Level> dim, int cx, int cz) { return Zones.at(dim, cx, cz) == null ? 0 : 0xC03070FF; }
 * });
 * }</pre>
 * Called on the client thread while chunks repaint; keep lookups cheap.
 */
public interface ChunkOverlay {

    /**
     * Any number that changes when the overlay's data changes.
     */
    int revision();

    /**
     * ARGB tint for the whole chunk, or 0 for none.
     */
    int fill(ResourceKey<Level> dimension, int chunkX, int chunkZ);

    /**
     * ARGB colour of the line drawn where this chunk meets a chunk with a different fill, or 0 for none.
     */
    default int border(ResourceKey<Level> dimension, int chunkX, int chunkZ) {
        return 0;
    }
}
