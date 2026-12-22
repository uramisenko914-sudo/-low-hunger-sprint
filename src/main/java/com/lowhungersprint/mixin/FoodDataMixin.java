package com.lowhungersprint.mixin;

import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FoodData.class)
public class FoodDataMixin {
    @Shadow
    private int foodLevel;

    @Inject(method = "hasEnoughFood", at = @At("HEAD"), cancellable = true)
    private void allowSprintAtOneHunger(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(this.foodLevel >= 1);
    }
}
