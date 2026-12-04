
package dev.viewkit;

import com.mojang.blaze3d.platform.InputConstants;
import com.mojang.logging.LogUtils;
import org.slf4j.Logger;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;

public class ViewKitClient implements ClientModInitializer {

    private static final Logger LOGGER = LogUtils.getLogger();

    // TEMPORARY: set to false or remove after testing.
    private static final boolean SNEAK_DEBUG = true;
    private static long sneakDebugTick;

    public static KeyMapping ZOOM, FREELOOK;
    private static boolean freelookToggled;

    @Override
    public void onInitializeClient() {
        ViewKitConfig.load();

        ClientPlayConnectionEvents.JOIN.register(
            (handler, sender, client) -> SneakState.reset()
        );

        ClientPlayConnectionEvents.DISCONNECT.register(
            (handler, client) -> SneakState.reset()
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

        // Register ViewKit's per-tick input handling.
        ClientTickEvents.END_CLIENT_TICK.register(ViewKitClient::tick);
    }

    private static void tick(Minecraft mc) {
        boolean screenOpen = mc.gui.screen() != null;
        boolean inWorld = mc.player != null && !screenOpen;

        // Zoom
        ZoomController.setActive(inWorld && ZOOM.isDown());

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
            want = FREELOOK.isDown();
        }

        FreelookController.setActive(inWorld && want, mc);

        // TEMPORARY SNEAK DIAGNOSTICS
        if (SNEAK_DEBUG) {
            long debugTick = ++sneakDebugTick;
            boolean screen = mc.gui.screen() != null;

            if (mc.player == null) {
                LOGGER.info(
                    "[ViewKit sneak-test] tick={} player=null screen={} keepSneakInGuis={} toggleCrouch={} wanted={} wasScreen={}",
                    debugTick,
                    screen,
                    ViewKitConfig.I.keepSneakInGuis,
                    mc.options.toggleCrouch().get(),
                    SneakState.wanted,
                    SneakState.wasScreen
                );
            } else {
                LOGGER.info(
                    "[ViewKit sneak-test] tick={} screen={} keepSneakInGuis={} toggleCrouch={} player.isShiftKeyDown={} input.keyPresses.shift={} keyShift.isDown={} wanted={} wasScreen={}",
                    debugTick,
                    screen,
                    ViewKitConfig.I.keepSneakInGuis,
                    mc.options.toggleCrouch().get(),
                    mc.player.isShiftKeyDown(),
                    mc.player.input.keyPresses.shift(),
                    mc.options.keyShift.isDown(),
                    SneakState.wanted,
                    SneakState.wasScreen
                );
            }
        }
    }
}
