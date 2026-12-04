<div align="center">
  <img src="src/main/resources/assets/viewkit/icon.png" alt="ViewKit logo" width="176" />

  <h1>ViewKit</h1>

  <p><strong>Lightweight camera and movement QoL for Minecraft.</strong></p>
  <p>Zoom in. Look around. Keep sneaking. No extra clutter.</p>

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

**ViewKit** is a lightweight, client-side Fabric mod that brings three camera and movement quality-of-life features together in one small mod:

- **Zoom** — smoothly adjust magnification with the mouse wheel while holding zoom.
- **Freelook** — orbit the camera without changing your character or movement direction.
- **Persistent toggle sneak** — keep toggled sneak active while inventories and other menus are open.

ViewKit does not require a separate configuration library. Its settings are stored in a readable JSON file that you can edit yourself.

> **Client-side mod:** ViewKit is installed on the player's client. A server does not need ViewKit for you to use its client-side camera features.

## Minecraft version support

| Minecraft version | Status |
| :--- | :--- |
| **26.2** | Supported — tested |
| **26.3** | Supported — tested |
| Other versions | Not tested / unsupported |

ViewKit uses Minecraft internals through mixins, so a game update can change or remove the methods the mod relies on. Only the versions listed above have been tested; other versions are not guaranteed to work.

## Features

### Zoom

- Hold **C** to zoom in; release it to smoothly return to the normal view.
- Scroll while holding the zoom key to adjust magnification.
- Starts at **2.5×** by default, with a configurable range of **1.2×** to **100×**.
- Each new hold starts at the default zoom level. The scrolled level is reused by the next hold only when `rememberLastZoom` is enabled.
- Optional mouse-sensitivity scaling helps keep aiming manageable while zoomed in.
- Scrolling to adjust zoom does not change the selected hotbar slot.

### Freelook

- Hold **V** to rotate the camera independently of the character and movement direction.
- From first person, freelook temporarily uses an orbiting third-person camera and returns to first person when released.
- In third person, freelook rotates the camera around the character.
- Can be switched from hold mode to toggle mode through `freelookToggle` in the configuration file.
- Toggle state is cleared when a menu opens, preventing unwanted camera control outside world interaction.

### Persistent toggle sneak

- Works with Minecraft's **Toggle Crouch** setting and ViewKit's `keepSneakInGuis` option enabled.
- Remembers whether toggle sneak was active before a screen opens, then keeps the player crouching while a GUI is open, including inventories, chests, and the pause menu.
- Reads the sneak key state again during normal gameplay after the GUI closes.
- Uses the player's sneak-state check rather than repeatedly toggling the key, avoiding input flicker.

## Screenshots

A closer look at ViewKit in action.

<table>
  <tr>
    <th width="50%">Normal Minecraft View</th>
    <th width="50%">ViewKit — Default Zoom (2.5×)</th>
  </tr>
  <tr>
    <td>
      <a href="screenshots/normal_view.png">
        <img src="screenshots/normal_view.png" alt="Normal Minecraft view without zoom" width="100%">
      </a>
    </td>
    <td>
      <a href="screenshots/default_zoom_view.png">
        <img src="screenshots/default_zoom_view.png" alt="ViewKit default zoom view" width="100%">
      </a>
    </td>
  </tr>
  <tr>
    <th>ViewKit — Maximum Zoom (100×)</th>
    <th>Freelook</th>
  </tr>
  <tr>
    <td>
      <a href="screenshots/max_zoom_view.png">
        <img src="screenshots/max_zoom_view.png" alt="ViewKit maximum zoom view" width="100%">
      </a>
    </td>
    <td>
      <a href="screenshots/freelook.png">
        <img src="screenshots/freelook.png" alt="ViewKit freelook in action" width="100%">
      </a>
    </td>
  </tr>
  <tr>
    <th colspan="2">Persistent Toggle Sneak</th>
  </tr>
  <tr>
    <td colspan="2" align="center">
      <a href="screenshots/persistent_sneak.png">
        <img src="screenshots/persistent_sneak.png" alt="ViewKit keeping toggle sneak active while a menu is open" width="75%">
      </a>
    </td>
  </tr>
</table>

## Requirements

ViewKit supports these Minecraft versions and matching Fabric API releases:

| Minecraft version | Fabric API version |
| :--- | :--- |
| **26.2** | `0.161.0+26.2` |
| **26.3** | `0.167.0+26.3` |

For both supported versions, you also need:

- Fabric Loader **0.20.1 or newer**
- **Java 25 or newer** to run the mod, as declared in `fabric.mod.json`

Use the Fabric API version listed for your Minecraft version. Other Minecraft versions are untested and unsupported; do not assume these builds will work with them.

## Installation

1. Install [Fabric Loader](https://fabricmc.net/use/installer/) for a supported Minecraft version.
2. Install the matching [Fabric API](https://modrinth.com/mod/fabric-api) version listed above.
3. Open [ViewKit releases](https://github.com/Device19MintADMIN/viewkit/releases) and download the JAR whose filename matches your Minecraft version.
4. Place the downloaded JAR in your Minecraft `mods` folder:
   - Windows: `%appdata%\.minecraft\mods`
   - Linux: `~/.minecraft/mods`
   - macOS: `~/Library/Application Support/minecraft/mods`
5. Launch the Fabric profile for the same Minecraft version as the JAR.

**Download the main mod JAR, not a `-sources.jar` file.** Never mix a ViewKit JAR for one Minecraft version with a Fabric API for a different Minecraft version.

## Controls

All ViewKit key bindings can be changed under **Options → Controls → Key Binds → ViewKit**.

| Action | Default | Behaviour |
| :--- | :---: | :--- |
| Zoom | `C` (hold) | Zoom in; scroll while holding to adjust magnification |
| Freelook | `V` (hold) | Rotate the camera independently of the character |

Freelook can optionally use toggle mode instead of hold mode through `freelookToggle` in the configuration file.

## Configuration

ViewKit creates its configuration file on first launch:

```text
.minecraft/config/viewkit.json
```

Close Minecraft before editing the file. Changes are read when the game starts.

| Option | Default | Description |
| :--- | :---: | :--- |
| `zoomDivisor` | `2.5` | Zoom level at the start of each hold |
| `zoomMin` | `1.2` | Minimum zoom level |
| `zoomMax` | `100.0` | Maximum zoom level |
| `scrollStep` | `0.2` | Zoom change per scroll notch (`0.2` = 20%) |
| `smoothSpeed` | `14.0` | Zoom animation speed; higher values are snappier |
| `scaleSensitivity` | `true` | Reduce mouse sensitivity while zoomed in |
| `rememberLastZoom` | `false` | Reuse the last scrolled zoom level on the next hold |
| `freelookToggle` | `false` | `true` = press to toggle; `false` = hold to freelook |
| `freelookThirdPersonFromFirst` | `true` | Use an orbiting third-person camera while freelooking from first person |
| `keepSneakInGuis` | `true` | Keep toggled sneak active while menus are open |

If the configuration format version changes in a future release, an older configuration may be reset so that new defaults can be applied. Keep a backup of custom settings you want to preserve.

## Building from source

### Prerequisites

- JDK **25** to run the build; the CI workflow builds with JDK 25.
- The compiled classes target **Java 21**.
- Gradle **9.6.0**
- Fabric Loom (configured in `gradle.properties`)

This repository does not include the Gradle wrapper, so install Gradle and run it directly.

### Build

```bash
git clone https://github.com/Device19MintADMIN/viewkit.git
cd viewkit
gradle build --no-daemon
```

The default local target is controlled by `gradle.properties`. The distributable JAR is written to:

```text
build/libs/
```

## Project structure

```text
viewkit/
├── .github/
│   ├── RELEASE_NOTES.md
│   └── workflows/
│       └── build.yml
├── screenshots/                  # Documentation screenshots
│   ├── default_zoom_view.png
│   ├── freelook.png
│   ├── max_zoom_view.png
│   ├── normal_view.png
│   └── persistent_sneak.png
├── src/
│   └── main/
│       ├── java/dev/viewkit/
│       │   ├── FreelookController.java
│       │   ├── KeyInputCompat.java
│       │   ├── SneakState.java
│       │   ├── ViewKitClient.java
│       │   ├── ViewKitConfig.java
│       │   ├── ZoomController.java
│       │   └── mixin/
│       │       ├── CameraMixin.java
│       │       ├── EntityMixin.java
│       │       ├── KeyboardInputMixin.java
│       │       ├── LocalPlayerMixin.java
│       │       └── MouseHandlerMixin.java
│       └── resources/
│           ├── assets/viewkit/
│           │   ├── icon.png
│           │   └── lang/
│           │       └── en_us.json
│           ├── fabric.mod.json
│           ├── viewkit.mixins.263.json
│           └── viewkit.mixins.json
├── .gitignore
├── build.gradle
├── gradle.properties
├── LICENSE
├── README.md
└── settings.gradle
```

The `screenshots/` directory contains documentation images only; these files are not included in the mod's Java or resource source sets and are not compiled into the mod JAR.

## Notes and known limitations

- Minecraft versions other than 26.2 and 26.3 are untested and unsupported, and are not guaranteed to work.
- ViewKit uses Minecraft internals through mixins. A Minecraft update can change a target method and cause a mixin to fail; check `.minecraft/logs/latest.log` when troubleshooting.
- Freelook from first person temporarily uses third-person camera rendering. Front-facing third-person freelook is not specially handled.
- ViewKit is a client-side mod; server-side behaviour and server rules still apply.

## Reporting issues

Found a bug, a broken Minecraft version, or an unexpected camera behaviour? Please open an issue in the [ViewKit issue tracker](https://github.com/Device19MintADMIN/viewkit/issues). Include your Minecraft version, Fabric Loader and Fabric API versions, and relevant details from `.minecraft/logs/latest.log`.

## License

ViewKit is released under the [MIT License](LICENSE).

---

<div align="center">
  <sub>ViewKit — the camera essentials, without the extra weight.</sub>
</div>
