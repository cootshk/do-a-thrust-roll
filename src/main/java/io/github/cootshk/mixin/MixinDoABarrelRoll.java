package io.github.cootshk.mixin;

import net.minecraft.server.network.ServerPlayNetworkHandler;
import nl.enjarai.doabarrelroll.DoABarrelRoll;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = DoABarrelRoll.class)
public class MixinDoABarrelRoll {
    @Inject(at=@At("TAIL"), method = "checkPermission", cancellable = true)
    private static void checkPermission(ServerPlayNetworkHandler handler, String permission, int operatorLevel, CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}