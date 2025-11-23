package io.github.cootshk.mixin;

import nl.enjarai.doabarrelroll.config.ModConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = ModConfig.class, remap = false)
public class MixinModConfig {
    @Inject(method = "getEnableThrust", at = @At(value = "INVOKE", target = "Lnl/enjarai/doabarrelroll/net/HandshakeClient;getConfig()Ljava/util/Optional;"), cancellable = true)
    public void onGetEnableThrust(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(true);
    }
}
