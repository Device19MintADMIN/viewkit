package dev.viewkit.mixin;

import dev.viewkit.FreecamController;
import dev.viewkit.SneakState;
import dev.viewkit.ViewKitConfig;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.player.ClientInput;
import net.minecraft.client.player.KeyboardInput;
import net.minecraft.world.entity.player.Input;
import net.minecraft.world.phys.Vec2;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin extends ClientInput {

    @Inject(method = "tick", at = @At("RETURN"), require = 1)
    private void viewkit$keepSneak(CallbackInfo ci) {
        Minecraft mc = Minecraft.getInstance();
        if (!SneakState.checkOwner(mc)) return;
        boolean screen = mc.gui.screen() != null;

        if (FreecamController.isActive()) {
            // Keys drive the camera only; the player just keeps its sneak state.
            boolean toggle = mc.options.toggleCrouch().get();
            boolean sneak = toggle && (ViewKitConfig.I.keepSneakInGuis
                    ? SneakState.wanted
                    : mc.options.keyShift.isDown());
            this.keyPresses = new Input(false, false, false, false, false, sneak, false);
            this.moveVector = Vec2.ZERO;
            SneakState.wasScreen = true; // restores toggle sneak after Freecam if a menu reset it
            return;
        }

        if (!ViewKitConfig.I.keepSneakInGuis || !mc.options.toggleCrouch().get()) {
            SneakState.wanted = false;
            SneakState.wasScreen = screen;
            return;
        }

        KeyMapping shift = mc.options.keyShift;
        Input p = this.keyPresses;
        boolean force = false;

        if (screen) {
            force = SneakState.wanted;                       // menu open: keep sneaking
        } else {
            if (SneakState.wasScreen && SneakState.wanted && !shift.isDown()) {
                shift.setDown(true);                         // menu just closed: toggle back ON once
                force = true;                                // and don't lose this tick
            } else {
                SneakState.wanted = p.shift();               // normal play: remember sneak state
            }
        }
        SneakState.wasScreen = screen;

        if (force && !p.shift()) {
            this.keyPresses = new Input(p.forward(), p.backward(), p.left(), p.right(), p.jump(), true, p.sprint());
        }
    }
}
