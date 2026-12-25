package dev.viewkit.mixin;

import dev.viewkit.FreecamController;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** No attacking, breaking or using items while the camera is detached. */
@Mixin(Minecraft.class)
public abstract class MinecraftMixin {

    @Inject(method = "startAttack", at = @At("HEAD"), cancellable = true, require = 1)
    private void viewkit$noAttack(CallbackInfoReturnable<Boolean> cir) {
        if (FreecamController.isActive()) cir.setReturnValue(false);
    }

    @Inject(method = "continueAttack", at = @At("HEAD"), cancellable = true, require = 1)
    private void viewkit$noBreaking(boolean down, CallbackInfo ci) {
        if (FreecamController.isActive()) ci.cancel();
    }

    @Inject(method = "startUseItem", at = @At("HEAD"), cancellable = true, require = 1)
    private void viewkit$noUse(CallbackInfo ci) {
        if (FreecamController.isActive()) ci.cancel();
    }
}
