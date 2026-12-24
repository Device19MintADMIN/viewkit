package dev.viewkit.mixin;

import dev.viewkit.FreecamController;
import dev.viewkit.FreelookController;
import dev.viewkit.ZoomController;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyArgs;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(Camera.class)
public abstract class CameraMixin {

    @Shadow private boolean detached;
    @Shadow protected abstract void setPosition(double x, double y, double z);
    @Shadow protected abstract void setRotation(float yRot, float xRot);

    // 26.2: FOV moved from GameRenderer#getFov to Camera#calculateFov
    @Inject(method = "calculateFov", at = @At("RETURN"), cancellable = true, require = 1)
    private void viewkit$zoom(CallbackInfoReturnable<Float> cir) {
        double f = ZoomController.factor();
        if (f > 1.0001) cir.setReturnValue((float) (cir.getReturnValueF() / f));
    }

    // 26.2: camera rotation hook moved from Camera#setup to Camera#alignWithEntity
    @ModifyArgs(method = "alignWithEntity",
            at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Camera;setRotation"),
            require = 1)
    private void viewkit$freelook(Args args) {
        if (FreelookController.isActive()) {
            args.set(0, FreelookController.yaw);
            args.set(1, FreelookController.pitch);
        }
    }

    @Inject(method = "alignWithEntity", at = @At("TAIL"), require = 1)
    private void viewkit$freecam(CallbackInfo ci) {
        if (!FreecamController.isActive()) return;
        FreecamController.move(Minecraft.getInstance());
        this.detached = true; // so your own player is drawn
        this.setRotation(FreecamController.yaw, FreecamController.pitch);
        this.setPosition(FreecamController.x, FreecamController.y, FreecamController.z);
    }
}
