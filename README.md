# Axolotl Client (Minecraft 26.2 / Fabric)

This is a minimal Fabric client mod project with a GitHub Actions build workflow.

## Build with GitHub Actions
1. Create a GitHub repository and upload all files from this project.
2. Open the **Actions** tab.
3. Select **Build Axolotl Client** and run **Run workflow**, or push a commit.
4. When the workflow finishes successfully, open the run and download the `AxolotlClient-26.2` artifact.
5. Extract the artifact ZIP. Copy the mod JAR from inside `build/libs` (usually `axolotl-client-0.1.0.jar`) into Aerix's Minecraft `mods` folder.

## Important
This starter mod only confirms that Fabric loads the mod and prints a message in the log.
It does **not** yet implement the cave intro/menu. That needs additional Minecraft client GUI and mixin code.
The version coordinates in `gradle.properties` and the Loom plugin version must exist and be compatible with the selected Minecraft/Fabric versions. If GitHub Actions reports a dependency/version resolution error, update those values to versions published for Minecraft 26.2.
