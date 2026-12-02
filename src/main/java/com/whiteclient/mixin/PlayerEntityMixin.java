package com.whiteclient.mixin;

import com.whiteclient.WhiteClient;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(PlayerEntity.class)
public class PlayerEntityMixin {
    @Inject(method = "getBlockInteractionRange", at = @At("RETURN"), cancellable = true)
    public void getReach(CallbackInfoReturnable<Double> cir) {
        if (WhiteClient.reachHack) {
            cir.setReturnValue(cir.getReturnValue() + 2.0);
        }
    }
}
