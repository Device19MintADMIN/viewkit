package dev.viewkit.mixin;

import dev.viewkit.FreecamController;
import net.minecraft.client.Minecraft;
import net.minecraft.client.ToggleKeyMapping;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ToggleKeyMapping.class)
public abstract class ToggleKeyMappingMixin {

    // Freecam: Shift/Ctrl move the camera and must not flip the player's sneak/sprint.
    @Inject(method = "setDown", at = @At("HEAD"), cancellable = true, require = 1)
    private void viewkit$freecamKeys(boolean down, CallbackInfo ci) {
        if (!FreecamController.isActive()) return;
        Minecraft mc = Minecraft.getInstance();
        Object self = this;
        if (self == mc.options.keyShift) FreecamController.shiftHeld = down;
        else if (self == mc.options.keySprint) FreecamController.sprintHeld = down;
        else return;
        if (down) ci.cancel(); // releases still pass, so held keys don't stick
    }
}
