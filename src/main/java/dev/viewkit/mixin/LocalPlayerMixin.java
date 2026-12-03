package dev.viewkit.mixin;

import dev.viewkit.ViewKitConfig;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {

    @Unique
    private static boolean viewkit$wantedSneak;

    @Inject(
        method = "isShiftKeyDown",
        at = @At("HEAD"),
        cancellable = true,
        require = 1
    )
    private void viewkit$keepSneakInGuis(
        CallbackInfoReturnable<Boolean> cir
    ) {
        Minecraft mc = Minecraft.getInstance();

        // Only apply this behavior when ViewKit's option and
        // Minecraft's toggle-sneak setting are both enabled.
        if (!ViewKitConfig.I.keepSneakInGuis
                || !mc.options.toggleCrouch().get()) {
            viewkit$wantedSneak = false;
            return;
        }

        KeyMapping sneak = mc.options.keyShift;

        if (mc.gui.screen() == null) {
            // Normal gameplay: remember the actual toggle state.
            // This also picks up vanilla's restored state when
            // the player closes a screen.
            viewkit$wantedSneak = sneak.isDown();

            cir.setReturnValue(viewkit$wantedSneak);
        } else if (viewkit$wantedSneak) {
            // A screen is open. Vanilla has released the key mapping,
            // but the player should remain crouched.
            cir.setReturnValue(true);
        }
    }
}
