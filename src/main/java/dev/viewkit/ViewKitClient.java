package dev.viewkit;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class ViewKitClient implements ClientModInitializer {

    public static KeyMapping ZOOM, FREELOOK, FREECAM, SETTINGS;
    private static boolean freelookToggled, zoomToggled;

    @Override
    public void onInitializeClient() {
        ViewKitConfig.load();

        ClientPlayConnectionEvents.JOIN.register(
            (handler, sender, client) -> SneakState.reset()
        );

        ClientPlayConnectionEvents.DISCONNECT.register(
            (handler, client) -> {
                SneakState.reset();
                FreecamController.stop();
            }
        );

        KeyMapping.Category cat = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("viewkit", "main")
        );

        ZOOM = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.viewkit.zoom",
                KeyInputCompat.keyboardType(),
                InputConstants.KEY_C,
                cat
            )
        );

        FREELOOK = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.viewkit.freelook",
                KeyInputCompat.keyboardType(),
                InputConstants.KEY_V,
                cat
            )
        );

        FREECAM = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.viewkit.freecam",
                KeyInputCompat.keyboardType(),
                InputConstants.KEY_U,
                cat
            )
        );

        SETTINGS = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                "key.viewkit.settings",
                KeyInputCompat.keyboardType(),
                InputConstants.KEY_K,
                cat
            )
        );

        // Register ViewKit's per-tick input handling.
        ClientTickEvents.END_CLIENT_TICK.register(ViewKitClient::tick);
    }

    private static void tick(Minecraft mc) {
        boolean screenOpen = mc.gui.screen() != null;
        boolean inWorld = mc.player != null && !screenOpen;

        // Freecam
        FreecamController.checkValid(mc);
        while (FREECAM.consumeClick()) {
            if (inWorld) FreecamController.toggle(mc);
        }
        if (FreecamController.isActive()) freelookToggled = false;

        // Zoom
        boolean zoom;
        if (ViewKitConfig.I.zoomToggle) {
            while (ZOOM.consumeClick()) {
                zoomToggled = !zoomToggled;
            }
            if (!inWorld) zoomToggled = false;
            zoom = zoomToggled;
        } else {
            while (ZOOM.consumeClick()) { } // drop presses queued in hold mode
            zoomToggled = false;
            zoom = ZOOM.isDown();
        }
        ZoomController.setActive(inWorld && zoom);

        while (SETTINGS.consumeClick()) {
            if (inWorld) mc.gui.setScreen(new ViewKitScreen());
        }

        // Freelook
        boolean want;

        if (ViewKitConfig.I.freelookToggle) {
            while (FREELOOK.consumeClick()) {
                freelookToggled = !freelookToggled;
            }

            if (!inWorld) {
                freelookToggled = false;
            }

            want = freelookToggled;
        } else {
            while (FREELOOK.consumeClick()) { }
            freelookToggled = false;
            want = FREELOOK.isDown();
        }

        FreelookController.setActive(inWorld && want && !FreecamController.isActive(), mc);
    }
}
