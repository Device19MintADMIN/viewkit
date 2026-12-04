# ViewKit 1.0.1 — Camera & Movement QoL

ViewKit is a lightweight, client-side Fabric mod that combines three useful camera and movement features:

- **Zoom** — Hold `C` to zoom, then scroll while holding to adjust magnification. Zoom transitions are smooth, mouse sensitivity can scale with the zoom level, and hotbar selection is unchanged.
- **Freelook** — Hold `V` to move the camera independently of the character. Freelook can use an orbiting third-person camera from first person and supports either hold or toggle mode.
- **Persistent Toggle Sneak** — Keep Minecraft's toggled sneak state active while inventories, chests, pause menus, and other GUIs are open.

## Minecraft support

ViewKit 1.0.1 is confirmed to support:

- Minecraft **26.2** — Fabric API `0.161.0+26.2`
- Minecraft **26.3** — Fabric API `0.167.0+26.3`

Other Minecraft versions are not tested or supported and are not guaranteed to work.

## Requirements

- Fabric Loader **0.20.1 or newer**
- Java **25 or newer**
- Fabric API matching the Minecraft version
- Client-side installation only

## Installation

1. Install Fabric Loader for your Minecraft version.
2. Install the matching Fabric API version listed above.
3. Download the ViewKit JAR whose filename contains your Minecraft version.
4. Place the main ViewKit JAR in your Minecraft `mods` folder:
   - Windows: `%appdata%\.minecraft\mods`
   - Linux: `~/.minecraft/mods`
   - macOS: `~/Library/Application Support/minecraft/mods`
5. Launch Minecraft with the matching Fabric profile.

**Each ViewKit JAR is specific to its Minecraft version.** Do not mix a JAR for 26.2 with a 26.3 installation or with a mismatched Fabric API version.

Download the main mod JAR, not a `-sources.jar` file.

## Configuration

ViewKit creates a readable JSON configuration file on first launch:

```text
.minecraft/config/viewkit.json
```

Close Minecraft before editing the file. Configuration changes are read when the game starts.

| Option | Default | Description |
| :--- | :---: | :--- |
| `zoomDivisor` | `2.5` | Starting zoom level for each hold |
| `zoomMin` | `1.2` | Minimum zoom level |
| `zoomMax` | `100.0` | Maximum zoom level |
| `scrollStep` | `0.2` | Zoom change per scroll notch |
| `smoothSpeed` | `14.0` | Zoom animation speed |
| `scaleSensitivity` | `true` | Reduce mouse sensitivity while zoomed in |
| `rememberLastZoom` | `false` | Reuse the last scrolled zoom level on the next hold |
| `freelookToggle` | `false` | Enable toggle mode instead of hold mode |
| `freelookThirdPersonFromFirst` | `true` | Use third-person orbit while freelooking from first person |
| `keepSneakInGuis` | `true` | Keep toggled sneak active while menus are open |

## Links

- [ViewKit repository](https://github.com/Device19MintADMIN/viewkit)
- [Report an issue or compatibility problem](https://github.com/Device19MintADMIN/viewkit/issues)

When reporting a problem, include your Minecraft version, Fabric Loader version, Fabric API version, ViewKit JAR filename, and relevant details from `.minecraft/logs/latest.log`.

---

**ViewKit — The camera essentials, without the extra weight. :>**
