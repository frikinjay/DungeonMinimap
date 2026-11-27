<p align="center"><img src="https://raw.githubusercontent.com/frikinjay/DungeonMinimap/main/description/turn.webp" alt="Turning on the spot by a riverbank. The minimap in the top right keeps north up while the player arrow turns, and zooms in with = and back out with -. Animals and monsters nearby show as their faces." width="836"></p>

Dungeon Minimap is a minimap in a notched frame, with the biome or the quest you're tracking written under it. It runs on the client; a server with it installed can decide what players are allowed to see.

It needs [Dungeon Config](https://github.com/frikinjay/dungeonconfig), which provides the settings screen.

<p align="center"><a href="https://github.com/frikinjay/DungeonMinimap/blob/main/DOCUMENTATION.md"><b>Documentation</b></a> &nbsp;·&nbsp; <a href="https://github.com/frikinjay/DungeonMap"><b>Dungeon&nbsp;Map</b></a> &nbsp;·&nbsp; <a href="https://github.com/frikinjay/DungeonParty"><b>Dungeon&nbsp;Party</b></a> &nbsp;·&nbsp; <a href="https://github.com/frikinjay/DungeonClaims"><b>Dungeon&nbsp;Claims</b></a></p>

## Looks

The default is a parchment look that matches Dungeon Map. There's also an outline look, light lines on dark glass, and a true-colour look. The frame can be square or round.

<p align="center"><img src="https://raw.githubusercontent.com/frikinjay/DungeonMinimap/main/description/styles.png" alt="The minimap in four looks, side by side: the default Dungeons parchment, the dark outline glass, true colour, and the round shape." width="546"></p>

## Layout

The layout editor moves the minimap to any spot on the screen and resizes it with the scroll wheel. Shape, rotation and style are one click each, and Reset puts it back in the corner.

<p align="center"><img src="https://raw.githubusercontent.com/frikinjay/DungeonMinimap/main/description/layout.gif" alt="The layout editor: the minimap is dragged from the top right to the top left, scrolled bigger, switched to a round shape, put back with Reset, switched back to square, and Done closes the editor." width="836"></p>

It stays out of the way: it hides while inventories and other screens are open (chat excepted), moves status effect icons below itself, and sits under boss bars.

## What it shows

- Nearby mobs as their faces, darker when they're below you and fainter when they're above, so a cave spider doesn't look like one on the surface.
- Other players, as heads or dots.
- Waypoints: Dungeon Map's when it's installed, its own otherwise. Far ones slide to the edge and point the way.
- Party members and the party home from Dungeon Party, quest objectives from Trailmark, and claimed land from Dungeon Claims and Open Parties and Claims.
- Light levels and slime chunks, the same way Dungeon Map marks them.
- Under the frame: biome or quest title, coordinates, and optionally facing, time, light, chunk and frame rate.

The map is drawn into one wrap-around texture, and only chunks that change are uploaded, so walking around costs very little. Zoom is smooth (<kbd>=</kbd> and <kbd>-</kbd>), and the map can keep north up or turn with you. Cave mode switches on underground and always in the Nether.

## Server rules

A server with Dungeon Minimap decides whether players may see caves, players, mobs, dropped items and coordinates. Coordinates can also hide when the server reduces debug info.

## Getting started

1. Install Dungeon Minimap and Dungeon Config.
2. The minimap shows in the top right. Use `/dminimap layout` (or bind the layout key in Controls) to move it.
3. The [documentation](https://github.com/frikinjay/DungeonMinimap/blob/main/DOCUMENTATION.md) lists every key, command and setting.
