# The Fletching Table Mod

The Fletching Table is an unused block in the game, so I decided to make it useful by adding a simpler way to craft tipped arrows.

Right click the table, put arrows in the first slot and a potion in the second one, then take your tipped arrows.

![The Fletching Table turning 64 arrows and a potion into 64 tipped arrows](https://raw.githubusercontent.com/TheHangel/the-fletching-table-mod/main/docs/images/fletching-table.png)

One potion works for up to 64 arrows, and it can be a normal, splash or lingering potion. In vanilla, you need a lingering potion for every 8 arrows.

# Preview

The result shows up as soon as both slots are filled. If you change your mind, just close the screen and you get your items back.

![Crafting swiftness and healing arrows in the Fletching Table](https://raw.githubusercontent.com/TheHangel/the-fletching-table-mod/main/docs/images/preview.gif)

# Add your own recipes

Fletching Table recipes are regular datapack recipes, so you can add your own without writing any code. It works for modpacks and servers too.

For example, this one turns a stack of arrows into spectral arrows with a single glowstone dust. Save it in your datapack as `data/my_pack/recipe/spectral_arrow.json`:

```json
{
  "type": "the_fletching_table_mod:fletching_table",
  "arrow": "minecraft:arrow",
  "potion": "minecraft:glowstone_dust",
  "result": {
    "id": "minecraft:spectral_arrow"
  }
}
```

![The example recipe in game: 64 arrows and glowstone dust giving 64 spectral arrows](https://raw.githubusercontent.com/TheHangel/the-fletching-table-mod/main/docs/images/custom-recipe.png)

`arrow` is the first slot, `potion` is the second one, and `result` is what you get. Despite their names, both slots accept any item or item tag, such as `#minecraft:planks`. Each craft uses one item from the second slot and gives as many results as there are items in the first.

# JEI / REI Integration

Both are optional. Browse every tipped arrow recipe, click the arrow in the table to open them, and fill the slots in one click.

![Tipped arrow recipes shown in the recipe viewer](https://raw.githubusercontent.com/TheHangel/the-fletching-table-mod/main/docs/images/jei-rei.png)

# Installation

Available for Fabric and NeoForge. On Fabric, you also need [Fabric API](https://modrinth.com/mod/fabric-api). For multiplayer, install the mod on both the server and the clients.

Found a bug or have an idea? Open an issue on [GitHub](https://github.com/TheHangel/the-fletching-table-mod/issues).
