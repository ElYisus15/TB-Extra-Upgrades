package com.elyisus.tbatmupg.mixins;

import com.elyisus.tbatmupg.ATMModItems;
import com.elyisus.tbatmupg.ATMTiers;
import com.tiviacz.travelersbackpack.init.ModCreativeTabs;
import com.tiviacz.travelersbackpack.init.ModDataComponents;
import com.tiviacz.travelersbackpack.init.ModItems;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.ItemContainerContents;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.List;

@Mixin(ModCreativeTabs.class)
public abstract class ATMCreativeTab {
    @Inject(method = "displayItems", at = @At(value = "INVOKE",
                    target = "Lnet/minecraft/world/item/CreativeModeTab$Output;accept(Lnet/minecraft/world/level/ItemLike;)V",
                    ordinal = 7, shift = At.Shift.AFTER))
    private static void TierUpgrades(CreativeModeTab.ItemDisplayParameters p, CreativeModeTab.Output o, CallbackInfo ci) {
        o.accept(ATMModItems.ALLTHEMODIUM_TIER_UPGRADE);
        o.accept(ATMModItems.VIBRANIUM_TIER_UPGRADE);
        o.accept(ATMModItems.UNOBTAINIUM_TIER_UPGRADE);
    }

    @Inject(method = "displayItems", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/CreativeModeTab$Output;accept(Lnet/minecraft/world/item/ItemStack;)V",
            ordinal = 4, shift = At.Shift.AFTER))
    private static void ATMTieredBackpacks(CreativeModeTab.ItemDisplayParameters p, CreativeModeTab.Output o, CallbackInfo ci) {
        o.accept(createATMBackpack((ATMTiers.ATMTier) ATMTiers.ALLTHEMODIUM));
        o.accept(createATMBackpack((ATMTiers.ATMTier) ATMTiers.VIBRANIUM));
        o.accept(createATMBackpack((ATMTiers.ATMTier) ATMTiers.UNOBTAINIUM));
    }

    private static ItemStack createATMBackpack(ATMTiers.ATMTier tier) {
        ItemStack stack = new ItemStack(ModItems.STANDARD_TRAVELERS_BACKPACK.get());
        stack.set(ModDataComponents.TIER, tier.getOrdinal());
        stack.set(ModDataComponents.STARTER_UPGRADES, ItemContainerContents.fromItems(List.of(ModItems.TANKS_UPGRADE.toStack())));
        return stack;
    }
}