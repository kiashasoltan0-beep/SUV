SUV Client - Forge 1.8.9 (red & black, cheat-free PvP client)

Modules: CPS, FPS, KeyStrokes, ArmorHUD, Zoom (hold C), Fullbright (toggle B), HUD toggle (H).
Keys can be changed in Options > Controls > SUV.

SETUP
1. Install JDK 8 + IntelliJ IDEA.
2. Download Forge MDK 1.8.9 (11.15.1.2318) from files.minecraftforge.net and unzip it.
3. Copy the "src" folder from this project into the MDK folder (replace its src).
   (If build.gradle here fails, keep the MDK's own build.gradle and just set version/group.)
4. In the MDK folder run:
     gradlew setupDecompWorkspace
     gradlew genIntellijRuns
     gradlew build
5. Take the jar from build/libs (not the -sources one) and put it in .minecraft/mods
6. In TLauncher install Forge 1.8.9 and launch.
