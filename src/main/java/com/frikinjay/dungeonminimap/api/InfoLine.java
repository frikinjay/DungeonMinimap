package com.frikinjay.dungeonminimap.api;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.network.chat.Component;
import org.jetbrains.annotations.Nullable;

/**
 * A line of text under the minimap, after its own lines. Asked a few times a second; return null to show nothing.
 * <pre>{@code
 * DungeonMinimapApi.addInfoLine("mymod:mana", player -> Component.literal("Mana " + Mana.of(player)));
 * }</pre>
 */
@FunctionalInterface
public interface InfoLine {

    @Nullable
    Component line(LocalPlayer player);
}
