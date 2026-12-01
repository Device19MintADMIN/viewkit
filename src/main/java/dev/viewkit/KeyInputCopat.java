package dev.viewkit;

import com.mojang.blaze3d.platform.InputConstants;

public final class KeyInputCompat {

    private KeyInputCompat() {
    }

    /**
     * Returns the keyboard input type compatible with
     * the current Minecraft version.
     *
     * MC 26.2: KEYSYM
     * MC 26.3+: KEYBOARD
     */
    public static InputConstants.Type keyboardType() {
        try {
            return Enum.valueOf(
                InputConstants.Type.class,
                "KEYBOARD"
            );
        } catch (IllegalArgumentException ignored) {
            return Enum.valueOf(
                InputConstants.Type.class,
                "KEYSYM"
            );
        }
    }
}
