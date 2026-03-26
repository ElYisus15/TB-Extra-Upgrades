package com.elyisus.tbatmupg.mixins;

import com.elyisus.tbatmupg.ATMModItems;
import com.tiviacz.travelersbackpack.handlers.NeoForgeEventHandler;
import net.minecraft.world.item.Item;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

@Mixin(NeoForgeEventHandler.class)
public class NeoForgeEventHandlerListUpgradeReplace {
    @Shadow @Final @Mutable
    public static List<Supplier<Item>> UPGRADES;
    @Inject(method = "<clinit>", at = @At("TAIL"))
    private static void replaceArray(CallbackInfo ci) {
        List<Supplier<Item>> ATMUPGRADES = new ArrayList<>(UPGRADES); {
            ATMUPGRADES.add(() -> ATMModItems.ALLTHEMODIUM_TIER_UPGRADE.get());
            ATMUPGRADES.add(() -> ATMModItems.VIBRANIUM_TIER_UPGRADE.get());
            ATMUPGRADES.add(() -> ATMModItems.UNOBTAINIUM_TIER_UPGRADE.get());
            UPGRADES = ATMUPGRADES;
        }
    }
}
