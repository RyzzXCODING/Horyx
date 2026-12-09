# Horyx

A performance-optimized fork of [Distant Horizons](https://gitlab.com/distant-horizons-team/distant-horizons) for Fabric.

## Overview

Horyx generates and renders simplified terrain beyond the normal view distance at a low performance cost, allowing you to see much farther without turning your game into a slideshow.

This is a personal-use fork based on Distant Horizons, rebranded and optimized for Minecraft with Fabric.

## Features

- **Distant terrain rendering** - See thousands of blocks beyond normal render distance
- **LOD generation** - Automatic level-of-detail terrain generation
- **Performance optimized** - CPU, GPU, and memory optimizations
- **Mod compatibility** - Works with Sodium, Iris, and other rendering mods
- **Configurable** - Extensive configuration options

## Supported Versions

| Minecraft | Fabric Loader | Java | Fabric API | Release JAR |
|-----------|--------------|------|------------|-------------|
| 1.21.11 | 0.20.1 | 21+ | 0.139.4+1.21.11 | `Horyx-1.21.11-Fabric-0.20.1.jar` |
| 26.3 | 0.20.1 | 21+ | 0.169.0+26.3 | `Horyx-26.3-Fabric-0.20.1.jar` |

## Installation

1. Install [Fabric Loader 0.20.1](https://fabricmc.net/use/installer/) for your Minecraft version
2. Install [Fabric API](https://modrinth.com/mod/fabric-api/versions) matching your MC version
3. Download the matching Horyx release from [GitHub Releases](https://github.com/RyzzXCODING/Horyx/releases)
4. Place the JAR in your `mods` folder

## Compatibility

- ✅ Sodium
- ✅ Iris
- ✅ Indium (required for Sodium)
- ✅ Lithium
- ✅ Mod Menu
- ✅ Chunky
- ❌ Vertigo (incompatible)

## Configuration

Press the "Mods" button on the main menu, select Horyx, and click "Configure" to access the configuration screen.

## Building from Source

```bash
# Clone with submodules
git clone --recursive https://github.com/RyzzXCODING/Horyx.git
cd Horyx

# Build for Minecraft 1.21.11 (requires Java 25 for build, Java 21 for runtime)
./gradlew :fabric:build -PmcVer=1.21.11

# Build for Minecraft 26.3 (requires Java 25 for build, Java 21+ for runtime)
./gradlew :fabric:build -PmcVer=26.3.0
```

The built JAR will be in `fabric/build/libs/`.

## Releases

- **Horyx 1.0.0 - Minecraft 1.21.11**: https://github.com/RyzzXCODING/Horyx/releases/tag/v1.0.1-mc1.21.11
- **Horyx 1.0.0 - Minecraft 26.3**: https://github.com/RyzzXCODING/Horyx/releases/tag/v1.0.0-mc26.3

## License

Horyx is licensed under the LGPL-3.0, same as the original Distant Horizons project.

**Original Distant Horizons authors:** James Seibel, Leonardo Amato, Cola, coolGi, Ran, Leetom, pshsh, Karnatour

**Horyx fork author:** Alpoyy

Source: https://gitlab.com/distant-horizons-team/distant-horizons

## Disclaimer

This is a personal-use fork not intended for redistribution. The original authors have granted permission for personal use only. Do not redistribute this fork without permission from the original authors.
