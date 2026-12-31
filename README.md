# Trainpack Toolkit — Minecraft Forge Mod

Trainpack Toolkit is a Minecraft Forge mod that adds two creative-mode helper items for planning and building Create-style train networks, modern roads, and other large infrastructure projects. Instead of guessing distances or counting track pieces by hand, you use the Surveyor Tool and the Track Blueprint to measure positions and rail lengths directly in-game, making it easier to lay out stations, depots, and long straight track or road segments while building in creative mode alongside modpacks like Create-based train and vehicle modpacks.

## Install

1. Install the matching Forge loader version for the Minecraft version noted in the release files (see `mods.toml` for the exact required ranges).
2. Download the `trainpackkit-1.0.0.jar` from the release or marketplace listing.
3. Place the jar in your Minecraft `mods` folder (create it if it does not exist, next to `saves` and `config`).
4. Start the game with the Forge profile. The mod has no other mod dependencies and no configuration file.

## Use

1. In creative mode, open the **Tools and Utilities** creative tab. You will find two new items:
   - **Surveyor Tool**
   - **Track Blueprint**
2. **Surveyor Tool:** right-click any block. The mod sends a chat message with the block's name and coordinates. If you surveyed a previous point, it also reports the straight-line distance between the two points. Each right-click overwrites the stored last point. This is useful for checking that track sections and road segments are the planned length.
3. **Track Blueprint:** right-click a block to set point A. A chat message confirms the stored position. Right-click a second, different block to get the Manhattan distance, the straight-line distance, and an approximate rail block count for a direct Create track run between the two points. The stored point is then cleared automatically. Right-clicking the same block again clears the stored point without measuring.
4. Run `/trainpackkit` in chat at any time to print a short usage summary of both items.

Both items work server-side, so the measurements also work on multiplayer servers if the mod is installed there.

---

More Minecraft mod projects by EnderDevelopment: https://github.com/EnderDevelopment

Project page: https://dash.enderdevelopment.com/community/cd288888-672b-465d-a79c-ecbaa96db1e9?utm_source=github&utm_medium=readme&utm_campaign=auto_publish&utm_content=cd288888-672b-465d-a79c-ecbaa96db1e9
