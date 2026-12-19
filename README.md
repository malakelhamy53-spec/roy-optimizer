# Roy Optimizer (Fabric, Minecraft 1.21.11)

Client-side mod that skips explosion and smoke particles so crystal PvP runs smoother.
Visual only, no gameplay changes.

## Build
1. Install Java 21 or newer.
2. In this folder run:
   - Windows: `gradlew.bat build`
   - Mac/Linux: `./gradlew build`
3. Your mod is `build/libs/roy-optimizer-1.0.0.jar` (NOT the `-sources` jar).
4. Put it in `.minecraft/mods` with Fabric Loader and Fabric API for 1.21.11.

Needs internet the first time (Gradle downloads Minecraft and Fabric).
This project is untested. If the build fails, send the error message.

## Build without installing anything (GitHub)
1. Make a free GitHub account and create a new repository.
2. Upload ALL the files from this folder (including the hidden `.github` folder).
3. Open the **Actions** tab, wait for the "build" run to finish (green check).
4. Open the run, download **Artifacts**, unzip it, and use `roy-optimizer-1.0.0.jar`.
