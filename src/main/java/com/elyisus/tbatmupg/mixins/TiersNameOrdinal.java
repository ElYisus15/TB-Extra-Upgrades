package com.elyisus.tbatmupg.mixins;

import com.elyisus.tbatmupg.ATMTiers;
import com.tiviacz.travelersbackpack.inventory.Tiers;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import java.util.Objects;

@Mixin(Tiers.class)
public class TiersNameOrdinal {
    @Inject(method = "of(Ljava/lang/String;)Lcom/tiviacz/travelersbackpack/inventory/Tiers$Tier;", at = @At("HEAD"), cancellable = true)
    private static void ofString(String name, CallbackInfoReturnable<ATMTiers.Tier> cir){
        if (Objects.equals(name, "allthemodium")) {
            cir.setReturnValue(ATMTiers.ALLTHEMODIUM);
        }
        if (Objects.equals(name, "vibranium")) {
            cir.setReturnValue(ATMTiers.VIBRANIUM);
        }
        if (Objects.equals(name, "unobtainium")) {
            cir.setReturnValue(ATMTiers.UNOBTAINIUM);
        }
    }

    @Inject(method = "of(I)Lcom/tiviacz/travelersbackpack/inventory/Tiers$Tier;", at = @At("HEAD"), cancellable = true)
    private static void ofOrdinal(int Ordinal, CallbackInfoReturnable<ATMTiers.Tier> cir){
        if (Ordinal == 5) {
            cir.setReturnValue(ATMTiers.ALLTHEMODIUM);
        }
        if (Ordinal == 6) {
            cir.setReturnValue(ATMTiers.VIBRANIUM);
        }
        if (Ordinal == 7) {
            cir.setReturnValue(ATMTiers.UNOBTAINIUM);
        }
    }
}