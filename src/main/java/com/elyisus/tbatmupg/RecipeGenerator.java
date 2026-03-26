package com.elyisus.tbatmupg;

import com.thevortex.allthemodium.registry.ModRegistry;
import com.tiviacz.travelersbackpack.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.Ingredient;
import java.util.concurrent.CompletableFuture;

import static com.elyisus.tbatmupg.tbatmupg.MODID;

public class RecipeGenerator extends RecipeProvider {
    public RecipeGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModRegistry.ATM_SMITHING.get()),
                        Ingredient.of(ModItems.NETHERITE_TIER_UPGRADE), Ingredient.of(ModRegistry.ALLTHEMODIUM_INGOT.get()),
                        RecipeCategory.MISC, ATMModItems.ALLTHEMODIUM_TIER_UPGRADE.get())
                .unlocks(getHasName(ModRegistry.ALLTHEMODIUM_INGOT.get()), has(ModRegistry.ALLTHEMODIUM_INGOT.get()))
                .save(output, id("allthemodium_tier_upgrade"));
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModRegistry.VIB_SMITHING.get()),
                        Ingredient.of(ATMModItems.ALLTHEMODIUM_TIER_UPGRADE), Ingredient.of(ModRegistry.VIBRANIUM_INGOT.get()),
                        RecipeCategory.MISC, ATMModItems.VIBRANIUM_TIER_UPGRADE.get())
                .unlocks(getHasName(ModRegistry.VIBRANIUM_INGOT.get()), has(ModRegistry.VIBRANIUM_INGOT.get()))
                .save(output, id("vibranium_tier_upgrade"));
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ModRegistry.UNO_SMITHING.get()),
                        Ingredient.of(ATMModItems.VIBRANIUM_TIER_UPGRADE), Ingredient.of(ModRegistry.UNOBTAINIUM_INGOT.get()),
                        RecipeCategory.MISC, ATMModItems.UNOBTAINIUM_TIER_UPGRADE.get())
                .unlocks(getHasName(ModRegistry.UNOBTAINIUM_INGOT.get()), has(ModRegistry.UNOBTAINIUM_INGOT.get()))
                .save(output, id("unobtainium_tier_upgrade"));
    }

    public static ResourceLocation id(String name) {
        return ResourceLocation.fromNamespaceAndPath(MODID, name);
    }
}
