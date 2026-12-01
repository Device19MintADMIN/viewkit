# ViewKit — Lightweight Camera & Movement QoL

**Three useful Minecraft features. One lightweight Fabric mod.**

ViewKit brings smooth zoom, independent camera movement, and persistent toggle sneak together in a small client-side mod.

No unnecessary configuration libraries. No complicated setup. Just the camera and movement conveniences you need.

## ✨ Features

- **Smooth Zoom**
  - Hold `C` to zoom in.
  - Scroll to adjust magnification while zooming.
  - Configurable zoom range from 1.2× to 100×.
  - Smooth zoom transitions and optional sensitivity scaling.
  - Your hotbar selection stays untouched while scrolling.

- **Freelook**
  - Hold `V` to look around independently of your character.
  - Orbiting third-person camera when freelooking from first person.
  - Works with third-person camera rotation.
  - Optional hold or toggle mode.

- **Persistent Toggle Sneak**
  - Keeps toggled sneak active while inventories and other GUIs are open.
  - Restores the expected sneak state when menus close.
  - Avoids repeatedly toggling the sneak input.

## 🎮 Compatibility

- **Minecraft:** See the attached JAR filenames for their target versions.
- **Mod loader:** Fabric
- **Java:** 25 or newer
- **Dependency:** Fabric API matching your Minecraft version
- **Environment:** Client-side

Only use a JAR matching your Minecraft version. Experimental or untested versions should not be considered officially supported.

## 📦 Installation

1. Install Fabric Loader for your Minecraft version.
2. Install the matching Fabric API.
3. Download the appropriate ViewKit JAR from the assets below.
4. Put the JAR into your `.minecraft/mods` folder.
5. Launch Minecraft using your Fabric installation.

**Important:** Download the main JAR, not a `-sources.jar` file.

## ⚙️ Configuration

ViewKit automatically creates its configuration file on first launch:

`config/viewkit.json`

You can customize zoom behaviour, mouse sensitivity, freelook mode, and persistent sneak settings there.

Close Minecraft before editing the configuration.

## 🧪 Beta notice

This is an experimental beta build of ViewKit.

Some features may behave unexpectedly, and Minecraft updates can affect the internal game hooks used by the mod. Please report bugs and compatibility problems through the [GitHub issue tracker](https://github.com/Device19MintADMIN/viewkit/issues).

When reporting a problem, include:

- Minecraft version
- Fabric Loader version
- Fabric API version
- ViewKit JAR filename
- Relevant information from `.minecraft/logs/latest.log`

## 📝 Development

ViewKit is open source and licensed under the MIT License.

- [Source code](https://github.com/Device19MintADMIN/viewkit)
- [Report an issue](https://github.com/Device19MintADMIN/viewkit/issues)

---

**ViewKit — The camera essentials, without the extra weight.**
