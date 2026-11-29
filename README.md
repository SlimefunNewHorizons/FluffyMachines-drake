<!-- credits:start -->
> **Credits & license.** Port and maintenance by [JackStar6677-1](https://github.com/JackStar6677-1) and [DrakesCraft Labs](https://github.com/SlimefunNewHorizons). Original authors: NCBPFluffyBear (plugin.yml). Upstream license: **GNU General Public License v3.0** (see [LICENSE](LICENSE)). Details: [docs/UPSTREAM_ATTRIBUTION.md](docs/UPSTREAM_ATTRIBUTION.md) · Policy: [Rights & Attribution](https://github.com/SlimefunNewHorizons/.github/blob/main/RIGHTS_AND_ATTRIBUTION.md). Independent community project, not affiliated with or endorsed by the original authors or the official Slimefun team.
>
> **Créditos y licencia.** Port y mantenimiento por [JackStar6677-1](https://github.com/JackStar6677-1) y [DrakesCraft Labs](https://github.com/SlimefunNewHorizons). Autores originales: NCBPFluffyBear (plugin.yml). Licencia original: **GNU General Public License v3.0**. Detalle en [docs/UPSTREAM_ATTRIBUTION.md](docs/UPSTREAM_ATTRIBUTION.md).
<!-- credits:end -->

> ### 🏰 ¡Únete a la Comunidad Oficial de DrakesCraft!
> 
> * 🎮 **IP del Servidor**: `mc.drakescraft.cl` *(Java 1.21.11 & Bedrock)*
> * 💬 **Discord Oficial**: [discord.gg/drakescraft](https://discord.gg/rv3vtXZTk7)
> * 🌐 **Web & Guía**: [web.drakescraft.cl](https://web.drakescraft.cl) — 🛒 **Tienda**: [web.drakescraft.cl/store](https://web.drakescraft.cl/store.html)
> 
> *¡Juega con este addon y más de 80 expansiones optimizadas en vivo en nuestra network de supervivencia técnica!*


> **Branches / Ramas.** `main`: Paper/Purpur 1.21.11 (Java 21). `port-26x`: Paper/Purpur 26.x (production: Purpur 26.2, Java 25). If another section of this README says otherwise, this note prevails. / Si otra seccion de este README dice otra cosa, prevalece esta nota.

# FluffyMachines

These are some thrown together machines made by me for fun :)
I pretty much add whatever comes to mind, is suggested by me, or other addons don't want to add.

Custom item settings can be changed in `plugins/Slimefun/Items.yml`

## Machines
**Auto Crafting Table**: Automatically crafts vanilla recipes

**Auto Armor Forge**: Automatically crafts Armor Forge recipes

**Auto Magic Workbench**: Automatically crafts Magic Workbench recipes

**Auto Ancient Altar**: Automatically crafts Ancient Altar recipes

**Auto Table Saw**: Automatically crafts Table Saw recipes

**Water Sprinkler**: Electric sprinkler that grows crops in a 2 block radius

**Backpack Loader**: Moves items from inventory to backpack

**Backpack Unloader**: Empties backpack into inventory

**Advanced Auto Disenchanter & Ancient Book**: Allows players to disenchant specific enchants from items. Requires an Ancient Book to operate.

**Electric Dust Fabricator**: Turns cobblestone into sifted ore

**Electric Dust Recycler**: Turns eight of the same dust into one sifted ore

**Advanced Charging Bench & ACB Upgrade Card**: A charging bench which can be upgraded using upgrade cards.

## Generators
**Crank Generator**: Multiblock machine that generates power when clicked

## Items
**Watering Can**: Waters plants and trees to speed up their growth

**Helicopter Hat**: Allows you to float upwards when sneaking

**Fireproof Rune**: Drop this on your items to prevent them from burning

**Dolly**: Allows players to pick up chests and place them back down elsewhere, while retaining their inventories.

## Tools
**Upgraded Explosive Pickaxe & Upgraded Explosive Shovel**: 5x5 variants of the default explosive tools, and break 5 blocks in front of the player instead of 2 blocks all around. By default, these tools trigger other plugins that listen to block breaks, i.e. McMMO (Players get xp for every block broken). These features can be toggled in Items.yml.

**Upgraded Lumber Axe**: Breaks all logs within 2 blocks of each other, as opposed to adjacent blocks that the default lumber axe targets. Intended to be used for strange trees like acacia and jungle, and even custom trees.

**Scythe**: Breaks 5 crops per swing

**Wrench**: Quickly breaks Slimefun cargo and energy components.

**Paxel**: A pickaxe, axe, and shovel all in one.

## Misc
**Ender Chest Extraction Node**: Moves items from ender chest to a chest

**Ender Chest Insertion Node**: Moves items from a chest to an ender chest

*The extraction and insertion nodes do no stack items in inventories, that costs more performance and can be handled by cargo.

**Foundry & Superheated Furnace**: Allows the storage of dusts, and can be instantly converted to and from their ingot form.

**Barrels**: Storage containers that store one type of item each

**Warp Pad & Warp Pad Configurator**: Short distance teleportation pads

**Alternate Elevator Plate**: Functions the same as Slimefun's Elevator Plates, but it uses a Chest GUI. Can be used for cosmetic effect, of if your server does not support elevators when a player is muted, this will work.

**Portable Charger**: Multiple tiered handheld charders that allow players to charge items anywhere

## FAQ
**Can cargo be used on the Foundry?**
*Yes, but you can not place it directly on the Superheated Furnace. Place down a chest in its place, put the cargo on the chest, and then replace the chest wth the Superheated Furnace.*

<!-- DRAKES-STATUS:BEGIN -->
> Estado de sincronizacion: **2026-04-24**.
> Baseline tecnico vigente: **Paper 1.21.1 + Java 21**.
> CI principal en `main`: **Gates 1-5 en verde**.
> Nota: el monorepo completo sigue en migracion incremental por lotes.
<!-- DRAKES-STATUS:END -->

---

## 📄 License & Upstream Attribution

This project is a sovereign fork maintained by [**JackStar6677-1**](https://github.com/JackStar6677-1) under [**DrakesCraft Labs**](https://github.com/SlimefunNewHorizons).

- **Original Project:** Created by the upstream authors and the open-source community.
- **DrakesCraft Optimizations:** Modernized for Paper/Purpur 1.21.11+, Java 21, high concurrency, asynchronous safety, and exploit/duplication prevention.
- **License:** Distributed under the original **GNU General Public License v3.0 (GPLv3)** (or original upstream license). See the [LICENSE](LICENSE) file for complete terms.
