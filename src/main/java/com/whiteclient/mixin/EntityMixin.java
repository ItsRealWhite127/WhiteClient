package com.whiteclient.mixin;

import com.whiteclient.WhiteClient;
import net.minecraft.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    public void getHitbox(CallbackInfoReturnable<net.minecraft.util.math.Box> cir) {
        if (WhiteClient.hitboxHack) {
            cir.setReturnValue(cir.getReturnValue().expand(0.5));
        }
    }
}
