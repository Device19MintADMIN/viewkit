package dev.viewkit.mixin;

import dev.viewkit.SneakState;
import net.minecraft.client.player.LocalPlayer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
    @Inject(method = "isShiftKeyDown", at = @At("RETURN"), cancellable = true)
    private void viewkit$sneak(CallbackInfoReturnable<Boolean> cir) {
        if (!cir.getReturnValueZ() && SneakState.holding(this)) cir.setReturnValue(true);
    }
}
