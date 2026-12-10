# VOID Menu

Fabric client mod for Minecraft 1.21.11. Mod id `voidmenu`, package `dev.voidmenu`.

Pinned toolchain: Fabric Loader 0.18.4, Fabric API 0.141.3+1.21.11, Loom 1.14-SNAPSHOT, Gradle 9.2.1, Java 21, Mojang official mappings.

Built automatically by GitHub Actions (`.github/workflows/build.yml`). The finished jar appears under the Actions tab as the `voidmenu-jar` artifact.


## Automation modules

The in-game VOID Menu lists modules from the central module registry. The current
registry includes Auto Eat, Auto Totem, Auto Pot, and Auto Crit alongside the
visual and performance modules.

- **Auto Eat**: eats from the hotbar below the configured hunger threshold.
- **Auto Totem**: keeps a totem in the offhand in solo worlds only.
- **Auto Pot**: uses a splash potion from the configured hotbar slot below the
  configured health threshold. Put a healing splash potion in that slot and aim
  at the ground.
- **Auto Crit**: queues a melee attack and attempts to time it during the falling
  critical-hit window.
