package com.elyisus.tbatmupg.mixins;

import com.elyisus.tbatmupg.ATMModItems;
import com.elyisus.tbatmupg.ATMTiers;
import com.tiviacz.travelersbackpack.common.recipes.BackpackUpgradeRecipe;
import com.tiviacz.travelersbackpack.components.RenderInfo;
import com.tiviacz.travelersbackpack.init.ModDataComponents;
import com.tiviacz.travelersbackpack.inventory.Tiers;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.SmithingRecipeInput;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(BackpackUpgradeRecipe.class)
public class RecipeAssembleInterceptor {
    @Shadow
    @Final
    private Ingredient addition;
    final ItemStack result;
    RecipeAssembleInterceptor(final ItemStack result) {
        this.result = result;
    }
    @Inject(method = "assemble(Lnet/minecraft/world/item/crafting/SmithingRecipeInput;Lnet/minecraft/core/HolderLookup$Provider;)Lnet/minecraft/world/item/ItemStack;",
    at = @At("HEAD"), cancellable = true)
    private void assembleSolver(SmithingRecipeInput input, HolderLookup.Provider provider, CallbackInfoReturnable<ItemStack> cir) {
        ItemStack result = input.getItem(1).transmuteCopy(this.result.getItem(), this.result.getCount());
        result.applyComponents(this.result.getComponentsPatch());
        ItemStack base = input.getItem(1);
        ItemStack addition = input.getItem(2);
        int tier = base.getOrDefault(ModDataComponents.TIER, 0);

        if (tier == 4 && addition.is(ATMModItems.ALLTHEMODIUM_TIER_UPGRADE)) {
            ATMupgradeInventory(result, ATMTiers.ALLTHEMODIUM);
            cir.setReturnValue(result);
        }

        if(addition.is(ATMTiers.of(tier).getTierUpgradeIngredient())) {
            ATMupgradeInventory(result, ATMTiers.of(tier).getNextTier());
            cir.setReturnValue(result);
        }
    }
    public void ATMupgradeInventory(ItemStack stack, ATMTiers.Tier nextTier) {
        stack.set(ModDataComponents.TIER, nextTier.getOrdinal());
        stack.set(ModDataComponents.STORAGE_SLOTS, nextTier.getStorageSlots());
        stack.set(ModDataComponents.UPGRADE_SLOTS, nextTier.getUpgradeSlots());
        stack.set(ModDataComponents.TOOL_SLOTS, nextTier.getToolSlots());
        if(stack.has(ModDataComponents.RENDER_INFO)) {
            stack.set(ModDataComponents.RENDER_INFO, ATMgetUpgradedTanksCapacity(stack, nextTier.getStorageSlots()));
        }
    }

    public RenderInfo ATMgetUpgradedTanksCapacity(ItemStack stack, int storageSlots) {
        boolean extended = storageSlots > 81;
        int rows = (int)Math.ceil((double)storageSlots / (extended ? 11 : 9)) + (extended ? 2 : 0);
        CompoundTag infoTag = stack.get(ModDataComponents.RENDER_INFO).compoundTag().copy();
        RenderInfo newInfo = new RenderInfo(infoTag);
        newInfo.updateCapacity(ATMTiers.of(stack.getOrDefault(ModDataComponents.TIER, 0)).getTankCapacityPerRow() * rows);
        return newInfo;
    }
}
