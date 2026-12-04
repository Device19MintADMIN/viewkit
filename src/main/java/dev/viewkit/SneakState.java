package dev.viewkit;

import net.minecraft.client.Minecraft;

public final class SneakState {
    public static boolean wanted, wasScreen;
    private static Object owner;

    private SneakState() {}

    public static boolean enabled(Minecraft mc) {
        return ViewKitConfig.I.keepSneakInGuis && mc.options.toggleCrouch().get();
    }

    public static void reset() { wanted = false; wasScreen = false; owner = null; }

    /** Call at the top of the input tick. Returns false if the tick should be skipped. */
    public static boolean checkOwner(Minecraft mc) {
        if (mc.player == null) { reset(); return false; }
        if (owner != mc.player) { reset(); owner = mc.player; } // respawn, world change
        return true;
    }

    /** Read-only. Used by the player hook. */
    public static boolean holding(Object player) {
        Minecraft mc = Minecraft.getInstance();
        return player == mc.player && wanted && mc.gui.screen() != null && enabled(mc);
    }
}
