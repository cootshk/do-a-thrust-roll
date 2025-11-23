package io.github.cootshk.mixin;

import nl.enjarai.doabarrelroll.compat.yacl.YACLImplementation;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(value = YACLImplementation.class, remap = false)
public class MixinYACLImplementation {
    @Redirect(method = "generateConfigScreen", at= @At(value = "INVOKE", target = "Lnl/enjarai/doabarrelroll/DoABarrelRollClient;isConnectedToRealms()Z"))
    private static boolean onGenerateConfigScreen() {
        return true;
    }
}
