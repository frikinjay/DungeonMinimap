package com.frikinjay.dungeonminimap.api;

import com.frikinjay.dungeonminimap.client.MinimapClient;
import com.frikinjay.dungeonminimap.client.MinimapRegistry;
import com.frikinjay.dungeonminimap.client.terrain.MiniTerrain;
import com.frikinjay.dungeonminimap.client.ui.MobIcons;
import com.frikinjay.dungeonminimap.config.MinimapConfig;
import net.minecraft.resources.Identifier;

/**
 * Dungeon Minimap's door for other mods: chunk overlays (claims, zones), pins, extra info lines, and a way to hide the
 * minimap for a while (cutscenes, boss intros). Client thread only. Keep calls in a class that only loads when
 * {@code isModLoaded("dungeonminimap")} is true.
 * <pre>{@code
 * DungeonMinimapApi.addMarkers("mymod:shrines", (dim, out) -> Shrines.near(dim).forEach(s ->
 *         out.accept(MinimapMarker.of(s.id(), s.x(), s.y(), s.z(), MinimapMarker.Icon.DIAMOND, 0xB39DDB))));
 * DungeonMinimapApi.hide("mymod:cutscene", true);
 * }</pre>
 */
public final class DungeonMinimapApi {

    public static final int VERSION = 1;

    private DungeonMinimapApi() {}

    public static void addOverlay(String id, ChunkOverlay overlay) {
        MinimapRegistry.addOverlay(id, overlay);
    }

    public static void removeOverlay(String id) {
        MinimapRegistry.removeOverlay(id);
    }

    public static void addMarkers(String id, MarkerProvider provider) {
        MinimapRegistry.addMarkers(id, provider);
    }

    public static void removeMarkers(String id) {
        MinimapRegistry.removeMarkers(id);
    }

    public static void addInfoLine(String id, InfoLine line) {
        MinimapRegistry.addInfoLine(id, line);
    }

    public static void removeInfoLine(String id) {
        MinimapRegistry.removeInfoLine(id);
    }

    /**
     * Hides (or shows again) the minimap for a reason of yours. It stays hidden while any reason is set.
     */
    public static void hide(String reason, boolean hidden) {
        MinimapRegistry.hide(reason, hidden);
    }

    /**
     * Whether the minimap is on screen right now.
     */
    public static boolean isVisible() {
        return MinimapClient.visible();
    }

    /**
     * Whether the minimap is showing a cave layer right now instead of the surface.
     */
    public static boolean showingCaves() {
        return MinimapClient.TERRAIN.layer() != MiniTerrain.SURFACE;
    }

    /**
     * The minimap's area on screen in GUI units as {x, y, width, height}, or null while it's hidden, so HUD mods can
     * stay clear of it.
     */
    public static int[] bounds() {
        return MinimapClient.bounds();
    }

    /**
     * Whether the Dungeons style is on, so overlays can pick matching colours.
     */
    public static boolean dungeonsStyle() {
        return MinimapConfig.STYLE.get() == MinimapConfig.Style.DUNGEONS;
    }

    /**
     * Gives a mob an exact face icon from part of a texture. Without one, mobs get an icon drawn from how they look in
     * the world. A resource pack can do the same with
     * {@code assets/<namespace>/textures/dungeonmap/mob_faces/<entity path>.png}, which Dungeon Map reads too.
     */
    public static void addMobFace(Identifier entity, Identifier texture, int u, int v, int width, int height,
                                  int textureWidth, int textureHeight) {
        MobIcons.addFace(entity, new MobIcons.Face(texture, u, v, width, height, textureWidth, textureHeight));
    }
}
