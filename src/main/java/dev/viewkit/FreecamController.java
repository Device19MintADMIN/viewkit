package dev.viewkit;

import net.minecraft.client.Minecraft;
import net.minecraft.world.phys.Vec3;

public final class FreecamController {
    private static boolean active;
    private static Object owner, world;
    public static double x, y, z;
    public static float yaw, pitch;
    private static long lastFrame;
    /** Raw Shift/Ctrl state, kept away from the player while Freecam is on. */
    public static boolean shiftHeld, sprintHeld;
    private static boolean shiftRaw, sprintRaw;

    /** Follows Minecraft's own hold/toggle choice for Sneak (down) and Sprint (boost). */
    public static void key(boolean sneakKey, boolean down) {
        Minecraft mc = Minecraft.getInstance();
        boolean toggle = sneakKey ? mc.options.toggleCrouch().get() : mc.options.toggleSprint().get();
        boolean pressed = down && !(sneakKey ? shiftRaw : sprintRaw);
        if (sneakKey) {
            shiftRaw = down;
            shiftHeld = toggle ? shiftHeld ^ pressed : down;
        } else {
            sprintRaw = down;
            sprintHeld = toggle ? sprintHeld ^ pressed : down;
        }
    }

    public static boolean isActive() {
        Minecraft mc = Minecraft.getInstance();
        return active && mc.player == owner && mc.level == world;
    }

    public static void toggle(Minecraft mc) {
        if (active) {
            stop();
            return;
        }
        if (mc.player == null || mc.level == null) return;

        Vec3 eye = mc.player.getEyePosition();
        x = eye.x;
        y = eye.y;
        z = eye.z;
        yaw = mc.player.getYRot();
        pitch = mc.player.getXRot();
        owner = mc.player;
        world = mc.level;
        lastFrame = System.nanoTime();
        shiftHeld = false;
        sprintHeld = false;
        shiftRaw = false;
        sprintRaw = false;
        active = true;
    }

    public static void stop() {
        active = false;
        owner = null;
        world = null;
    }

    /** Called every tick: drops Freecam on death, respawn or world change. */
    public static void checkValid(Minecraft mc) {
        if (active && (!isActive() || !mc.player.isAlive())) stop();
    }

    public static void turn(double yRot, double xRot) {
        yaw += (float) yRot * 0.15f;
        pitch = Math.max(-90f, Math.min(90f, pitch + (float) xRot * 0.15f));
    }

    /** Called every frame from the camera mixin. */
    public static void move(Minecraft mc) {
        long now = System.nanoTime();
        double seconds = Math.min((now - lastFrame) / 1.0e9, 0.1);
        lastFrame = now;
        if (mc.gui.screen() != null) {
            shiftRaw = false;
            sprintRaw = false;
            return;
        }
        // Going up cancels a toggled descent.
        if (mc.options.keyJump.isDown() && mc.options.toggleCrouch().get()) shiftHeld = false;

        double forward = axis(mc.options.keyUp.isDown(), mc.options.keyDown.isDown());
        double left = axis(mc.options.keyLeft.isDown(), mc.options.keyRight.isDown());
        double up = axis(mc.options.keyJump.isDown(), shiftHeld);

        double length = Math.sqrt(forward * forward + left * left + up * up);
        if (length == 0) return;

        double speed = ViewKitConfig.I.freecamSpeed;
        if (sprintHeld) speed *= ViewKitConfig.I.freecamBoostMultiplier;
        double step = speed * seconds / length;

        double rad = Math.toRadians(yaw);
        double sin = Math.sin(rad), cos = Math.cos(rad);
        x += (-sin * forward + cos * left) * step;
        z += (cos * forward + sin * left) * step;
        y += up * step;
    }

    private static double axis(boolean positive, boolean negative) {
        return (positive ? 1 : 0) - (negative ? 1 : 0);
    }
}
