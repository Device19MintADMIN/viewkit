<div align="center">
  <img src="src/main/resources/assets/viewkit/icon.png" alt="ViewKit logo" width="176" />

  <h1>ViewKit</h1>

  <p><strong>Lightweight camera and movement QoL for Minecraft.</strong></p>
  <p>Zoom in. Look around. Fly the camera. Keep sneaking.</p>

  <p>
    <a href="https://github.com/Device19MintADMIN/viewkit/releases">
      <img src="https://img.shields.io/badge/Releases-GitHub-181717?logo=github&logoColor=white" alt="ViewKit releases" />
    </a>
    <a href="https://fabricmc.net/">
      <img src="https://img.shields.io/badge/Mod%20loader-Fabric-dbd0b4" alt="Fabric" />
    </a>
    <a href="https://adoptium.net/temurin/releases/">
      <img src="https://img.shields.io/badge/Java-25%2B-orange?logo=openjdk&logoColor=white" alt="Java 25 or newer" />
    </a>
    <a href="LICENSE">
      <img src="https://img.shields.io/github/license/Device19MintADMIN/viewkit" alt="MIT license" />
    </a>
  </p>

  <p>
    <a href="#features">Features</a> ·
    <a href="#screenshots">Screenshots</a> ·
    <a href="#installation">Installation</a> ·
    <a href="#controls">Controls</a> ·
    <a href="#configuration">Configuration</a> ·
    <a href="#building-from-source">Build from source</a>
  </p>
</div>

---

## About

**ViewKit** is a lightweight, client-side Fabric mod with four camera and movement features: **Zoom**, **Freelook**, **Freecam** and **persistent toggle sneak**. It needs no separate configuration or menu library.

> A server does not need ViewKit installed. Server rules still apply.

## Minecraft version support

| Minecraft version | Status | Tested with Fabric API |
| :--- | :--- | :--- |
| **26.2** | Supported, also tested with Sodium | `0.161.2+26.2` |
| **26.4.1** | Supported, also tested with Sodium | `0.170.1+26.4.1` |
| **26.3** | No longer supported (use ViewKit 1.0.1) | |

Other versions are untested. ViewKit relies on mixins, so a game update can break it.

## Features

### Zoom

- Hold **C** (or switch to toggle mode). Scroll to adjust, from **1.2×** to **100×**.
- Starts at **2.5×** by default. Can optionally remember the last scrolled level.
- Mouse sensitivity scales down while zoomed, and the hotbar doesn't scroll.

### Freelook

- Hold **V** (or switch to toggle mode) to look around without turning your character.
- From first person, it temporarily uses a third-person orbit camera.

### Freecam

- Press **U** to detach the camera and fly it; press **U** again to return.
- Your character is not steered by your keys, but gravity and knockback still affect it.
- **WASD** to move, **Space** to go up (hold).
- **Shift** (down) and **Ctrl** (boost) follow your Minecraft Sneak and Sprint hold/toggle settings. With toggled descent, pressing Space cancels it.
- Attacking, breaking and using items are disabled.
- Turns off on death, disconnect or world change.

### Persistent toggle sneak

- With Minecraft's **Toggle Crouch** on, you stay crouched while menus and inventories are open.
- Freecam keeps your sneak state.

## Screenshots

<table>
  <tr>
    <th width="50%">Normal Minecraft View</th>
    <th width="50%">Default Zoom (2.5×)</th>
  </tr>
  <tr>
    <td><img src="screenshots/normal_view.png" alt="Normal Minecraft view without zoom" width="100%"></td>
    <td><img src="screenshots/default_zoom_view.png" alt="ViewKit default zoom view" width="100%"></td>
  </tr>
  <tr>
    <th>Maximum Zoom (100×)</th>
    <th>Freelook</th>
  </tr>
  <tr>
    <td><img src="screenshots/max_zoom_view.png" alt="ViewKit maximum zoom view" width="100%"></td>
    <td><img src="screenshots/freelook.png" alt="ViewKit freelook in action" width="100%"></td>
  </tr>
  <tr>
    <th colspan="2">Persistent Toggle Sneak</th>
  </tr>
  <tr>
    <td colspan="2" align="center"><img src="screenshots/persistent_sneak.png" alt="Toggle sneak staying active while a menu is open" width="75%"></td>
  </tr>
</table>

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/installer/) **0.20.1 or newer** (Java **25+** required).
2. Install [Fabric API](https://modrinth.com/mod/fabric-api) for your Minecraft version.
3. Download the matching ViewKit JAR from [Releases](https://github.com/Device19MintADMIN/viewkit/releases) (not `-sources.jar`).
4. Put both JARs in your `mods` folder and remove any older ViewKit JAR.

## Controls

Rebind under **Options → Controls → Key Binds → ViewKit**.

| Action | Default |
| :--- | :---: |
| Zoom | `C` |
| Freelook | `V` |
| Freecam | `U` |
| ViewKit settings | `K` |

## Configuration

Press **K** in-game for toggle/hold modes, zoom and Freecam speeds. All options are stored in `.minecraft/config/viewkit.json`. Close Minecraft before editing it by hand.

| Option | Default | Description |
| :--- | :---: | :--- |
| `zoomDivisor` | `2.5` | Starting zoom level |
| `zoomMin` / `zoomMax` | `1.2` / `100.0` | Zoom range |
| `scrollStep` | `0.2` | Zoom change per scroll notch (20%) |
| `smoothSpeed` | `14.0` | Zoom animation speed |
| `scaleSensitivity` | `true` | Lower mouse sensitivity while zoomed |
| `rememberLastZoom` | `false` | Reuse the last zoom level |
| `zoomToggle` | `false` | Toggle instead of hold |
| `freelookToggle` | `false` | Toggle instead of hold |
| `freelookThirdPersonFromFirst` | `true` | Orbit camera when freelooking from first person |
| `keepSneakInGuis` | `true` | Keep toggled sneak in menus |
| `freecamSpeed` | `10.0` | Blocks per second (1 to 50) |
| `freecamBoostMultiplier` | `3.0` | Boost multiplier (1 to 10) |

Settings from 1.0.1 are kept. A broken config, or one from a very old format, is backed up before defaults are written.

## Building from source

Needs JDK **25** and Gradle **9.8.0** (no wrapper is included).

```bash
git clone https://github.com/Device19MintADMIN/viewkit.git
cd viewkit
gradle build --no-daemon
```

This builds for 26.2. For 26.4.1:

```bash
gradle build --no-daemon -Pminecraft_version=26.4.1 -Pfabric_api_version=0.170.1+26.4.1
```

The JAR is written to `build/libs/`.

## Known limitations

- Freecam only shows terrain your client has received from the server around your character.
- Many servers restrict Freecam. Check the rules before using it.
- Front-facing third-person freelook is not specially handled.

## Reporting issues

Open an issue in the [issue tracker](https://github.com/Device19MintADMIN/viewkit/issues) with your Minecraft, Fabric Loader and Fabric API versions, and `.minecraft/logs/latest.log`.

## License

[MIT License](LICENSE).

---

<div align="center">
  <sub>ViewKit: the camera essentials, without the extra weight.</sub>
</div>
