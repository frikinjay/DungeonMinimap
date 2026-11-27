# Dungeon Minimap documentation

Dungeon Minimap is a client-side minimap. A server with it installed can set rules for what players see. It needs
Dungeon Config.

## Keys

| Key | What it does |
|---|---|
| <kbd>=</kbd> / <kbd>-</kbd> | Zoom in or out (move to the keypad + and - when taken) |
| <kbd>Alt</kbd> + <kbd>K</kbd> | Claims on the minimap on or off |
| <kbd>B</kbd> | Quick waypoint, only without Dungeon Map (moves to . when B is taken) |
| <kbd>F7</kbd> | Light levels on or off, only without Dungeon Map, which uses F7 itself (moves to F6 when taken) |
| unbound | Show or hide the minimap, layout editor, slime chunks on or off |

Keys can be bound to chords in the Controls screen: hold the keys, then let go.

## Commands

Client side, no permission needed.

| Command | What it does |
|---|---|
| `/dminimap toggle` | Show or hide the minimap |
| `/dminimap zoom <blocks>` | Blocks shown across the minimap |
| `/dminimap shape square` / `circle` | Frame shape |
| `/dminimap style color` / `dungeons` / `outline` / `parchment` | Look: true colour, or the Dungeons look in its outline or parchment version |
| `/dminimap rotate` | Turn the map with you, or keep north up |
| `/dminimap caves auto` / `always` / `never` | When cave mode is used |
| `/dminimap layout` | Open the layout editor |
| `/dminimap waypoint add [name]` | Add a waypoint where you stand |
| `/dminimap waypoint remove <name>` | Remove a waypoint |
| `/dminimap waypoint list` | List waypoints |

The waypoint commands use Dungeon Minimap's own waypoints, for when Dungeon Map isn't installed.

## Layout editor

Drag the minimap anywhere and scroll over it to resize it. The buttons along the bottom switch the shape, rotation and
style, Reset puts the minimap back in its corner at its normal size, All Settings opens the settings screen, and Done
closes the editor.

## What it shows

- **Terrain**, from loaded chunks only, read on a time budget into one wrap-around texture. Only chunks that change
  are uploaded, so walking never re-uploads the whole map. Cave mode switches on underground and always in the
  Nether. Modded dimensions work like vanilla ones.
- **Mobs** as their faces (hostile, neutral and passive can each be turned off), darker below you and fainter above
  you, within `heightRange` blocks of your height. Tiny heads are drawn bigger. Dropped items are off by default.
- **Players** as heads or dots, with optional names.
- **Waypoints**: Dungeon Map's when it's installed, otherwise Dungeon Minimap's own. Far ones are pinned to the edge,
  pointing the way. Party members and the party home come from Dungeon Party, quest objectives from Trailmark.
- **Claims** from Dungeon Claims and Open Parties and Claims, baked into the terrain. OPAC forceloads are outlined in
  gold.
- **Light levels and slime chunks.** With Dungeon Map installed, the minimap uses the map's slime-chunk answers from
  the server; on its own, slime chunks work in singleplayer.
- **The info block** under the frame: the quest you're tracking or your biome, then coordinates, and optionally
  facing, time of day, block light, chunk and frame rate. Other mods can add lines (Dungeon Claims says whose land
  you're on).

## Staying out of the way

The minimap hides while an inventory or any other screen except chat is open, so item lists like JEI and REI stay
clear. It moves the status effect icons below itself when it's in the top right corner, sits under boss bars, and
hides while the F3 screen is open.

## Server rules

A server with Dungeon Minimap installed decides whether players may see caves, other players, mobs, dropped items and
coordinates (the settings marked "(server)" below). Coordinates also hide when the server reduces debug info, unless
`respectReducedDebug` is off.

## Settings

`config/dungeonminimap/dungeonminimap.json5`, or the in-game settings screen.

| Setting | Default | What it does |
|---|---|---|
| `enabled` | `true` | Show the minimap |
| `style` | `"DUNGEONS"` | Color shows terrain in its real colours like most minimaps. Dungeons uses the Minecraft Dungeons II look. |
| `dungeonsLook` | `"PARCHMENT"` | With the Dungeons style: Outline draws terrain as light lines on dark glass like the Dungeons II minimap, Parchment matches the parchment world map |
| `shape` | `"SQUARE"` | Square like Dungeons II, or round |
| `sizePercent` | `24` | Size as a share of the screen height |
| `anchor` | `"TOP_RIGHT"` | Screen corner the minimap sits in |
| `offsetX` | `8` | Distance from the side of the screen |
| `offsetY` | `8` | Distance from the top or bottom of the screen |
| `zoomBlocks` | `96` | Blocks shown across the minimap |
| `rotate` | `false` | Turn the map with you instead of keeping north up |
| `compass` | `"NORTH"` | Compass letters on the frame |
| `chunkGrid` | `false` | Show chunk borders |
| `caveMode` | `"AUTO"` | Show caves while you're underground |
| `terrainOpacityPercent` | `100` | How solid the terrain is drawn |
| `heightShadingPercent` | `60` | How strongly slopes are shaded in the Color style |
| `expandChip` | `true` | Show the open-map key in the corner when Dungeon Map is installed |
| `hudScalePercent` | `100` | Size of the frame, text and markers, relative to the normal GUI scale |
| `hideInScreens` | `true` | Hide while an inventory or any other screen is open (chat excepted), so item lists like JEI and REI stay clear |
| `moveEffects` | `true` | Move the status effect icons below the minimap when it's in the top right corner |
| `hideWithDebug` | `true` | Hide while the F3 debug screen is open |
| `styleSource` | `"LOCAL_FIRST"` | Which style sheet wins when a server sends one: yours (config/dungeonminimap/style.css) or the server's. Local Only ignores the server's. |
| `shareStyle` | `false` | Send this server's config/dungeonminimap/style.css to players, who choose whether it or their own wins |
| `scanBudgetMs` | `0.75` | Time per tick spent reading chunks |
| `players` | `true` | Show other players |
| `playerIcons` | `"HEADS"` | How other players are drawn |
| `playerNames` | `false` | Write player names under them |
| `mobNames` | `"NAMED"` | Names under mobs: none, only mobs with a name tag, or every mob |
| `lightLevels` | `false` | Mark where monsters can spawn: red at any time, yellow only at night |
| `lightLevelRange` | `40` | How far around you light levels are checked |
| `slimeChunks` | `false` | Tint slime chunks green (singleplayer, or any server when Dungeon Map is installed and the server shares them) |
| `claims` | `true` | Show claimed land from Dungeon Claims and Open Parties and Claims |
| `hostileMobs` | `true` | Show hostile mobs |
| `neutralMobs` | `true` | Show neutral mobs, like wolves and endermen |
| `mobFaces` | `true` | Draw mobs as face icons; off draws coloured dots |
| `mobLimit` | `60` | Most mobs drawn at once, nearest first |
| `passiveMobs` | `true` | Show animals and other passive mobs |
| `items` | `false` | Show dropped items |
| `heightRange` | `24` | Only show mobs within this many blocks above or below you |
| `title` | `true` | The big line under the minimap: the quest you're tracking, or else your biome |
| `coordinates` | `true` | Your position |
| `biome` | `true` | The biome you're in |
| `facing` | `false` | The direction you're facing |
| `time` | `false` | Time of day |
| `light` | `false` | Block light where you stand |
| `chunk` | `false` | The chunk you're in |
| `fps` | `false` | Frames per second |
| `respectReducedDebug` | `true` | Hide coordinates when the server reduces debug info |
| `showWaypoints` | `true` | Show waypoints on the minimap |
| `pinToEdge` | `true` | Keep far waypoints on the edge of the minimap, pointing the way |
| `netherWaypointsInOverworld` | `true` | Show Nether waypoints in the Overworld at 8x scale (Dungeon Map's own setting is used when it's installed) |
| `overworldWaypointsInNether` | `true` | Show Overworld waypoints in the Nether at 1/8 scale (Dungeon Map's own setting is used when it's installed) |
| `worldIcons` | `true` | Show waypoints in the world (Dungeon Map does this itself when installed) |
| `deathPoints` | `true` | Mark where you die (when Dungeon Map isn't installed) |
| `allowCaves` | `true` | Players may see caves (server) |
| `allowPlayerRadar` | `true` | Players may see other players (server) |
| `allowMobRadar` | `true` | Players may see mobs (server) |
| `allowItemRadar` | `true` | Players may see dropped items (server) |
| `allowCoordinates` | `true` | Players may see coordinates (server) |
| `menuBackground` | `""` | Picture, animated GIF or video behind this settings menu: a file in config/dungeonminimap/bg, a link, a link to a .txt list of links, or empty for a random one from that folder (none turns it off) |
| `menuBackgroundBlurPercent` | `0` | How strongly the menu background is blurred, 0 for sharp |
| `menuBackgroundDimPercent` | `55` | How much the menu background picture is darkened |
| `menuBackgroundFps` | `30` | Frame rate for video and animated GIF menu backgrounds |
| `menuMusic` | `""` | Music while this settings menu is open: a file in config/dungeonminimap/bgmusic, a link, or empty for random tracks from that folder (none turns it off) |
| `menuMusicVolumePercent` | `30` | Volume of the settings menu music |

## Styling

`config/dungeonminimap/style.css` controls every colour, size, font and shape, frame notches included, and reloads
while the game runs.

- `presets/dungeons.css` is the full reference.
- `@import "presets/vanilla.css";` gives a vanilla look.
- A server with `shareStyle` on sends its sheet, and each player's `styleSource` decides which sheet wins.

## Data

Standalone waypoints are saved in `saves/<world>/dungeonminimap/waypoints.json` in singleplayer and in
`config/dungeonminimap/serverdata/<server>/waypoints.json` on servers. Settings are in
`config/dungeonminimap/dungeonminimap.json5`.

## For mod developers

`com.frikinjay.dungeonminimap.api.DungeonMinimapApi`:

```java
DungeonMinimapApi.addOverlay("mymod:zones", new ChunkOverlay() { ... });   // baked into the terrain, turns and clips with it
DungeonMinimapApi.addMarkers("mymod:shrines", (dim, out) -> out.accept(MinimapMarker.of("s1", x, y, z, MinimapMarker.Icon.DIAMOND, 0xB39DDB)));
DungeonMinimapApi.addInfoLine("mymod:mana", player -> Component.literal("Mana " + Mana.of(player)));
DungeonMinimapApi.hide("mymod:cutscene", true);
int[] area = DungeonMinimapApi.bounds();   // keep your HUD clear of it
```

The API's source is in [src/main/java/com/frikinjay/dungeonminimap/api](src/main/java/com/frikinjay/dungeonminimap/api).
