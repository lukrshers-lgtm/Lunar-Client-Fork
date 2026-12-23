# Lunar Client Forge Remake (1.8.9)

A separate Minecraft Forge 1.8.9 mod project built inside this repository.

## Assets
The mod packages the existing files from `Resources/1.8.9` directly. No replacement logos, backgrounds, icons, or textures are generated or added by the build.

## Build
Requires Java 8 and Gradle 4.10.3:

```bash
gradle clean build
```

The mod jar is created in `build/libs`.

## Current starter functionality
- Forge 1.8.9 client-only mod entrypoint.
- Press Right Shift to open the starter menu.
- The menu reads the existing `lunar/backgrounds/panorama_0.png` resource from this repository.

This is the initial Forge integration layer; the repository's resource pack does not itself contain the original Lunar Client Java implementation.
