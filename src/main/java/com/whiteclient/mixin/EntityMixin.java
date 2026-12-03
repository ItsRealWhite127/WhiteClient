package com.whiteclient.mixin;

import com.whiteclient.WhiteClient;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Box;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Entity.class)
public class EntityMixin {
    @Inject(method = "getBoundingBox", at = @At("RETURN"), cancellable = true)
    public void getHitbox(CallbackInfoReturnable<Box> cir) {
        if (WhiteClient.hitboxHack) {
            Box original = cir.getReturnValue();
            cir.setReturnValue(original.expand(0.5, 0.0, 0.5)); // يوسع بس للجوانب، ما يطير
        }
    }
}
