package com.elyisus.tbatmupg;

import net.allthemods.allthemodium.core.registry.ATMItems;
import com.tiviacz.travelersbackpack.init.ModItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SmithingTransformRecipeBuilder;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.concurrent.CompletableFuture;

public class RecipeGenerator extends RecipeProvider {
    public RecipeGenerator(HolderLookup.Provider provider, RecipeOutput output) {
        super(provider, output);
    }

    @Override
    protected void buildRecipes() {
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ATMItems.ALLTHEMODIUM_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ModItems.NETHERITE_TIER_UPGRADE.get()), Ingredient.of(ATMItems.ALLTHEMODIUM_INGOT.get()),
                        RecipeCategory.MISC, ATMModItems.ALLTHEMODIUM_TIER_UPGRADE.get())
                .unlocks(getHasName(ATMItems.ALLTHEMODIUM_INGOT.get()), has(ATMItems.ALLTHEMODIUM_INGOT.get()))
                .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath("tbatmupg", "allthemodium_tier_upgrade")));
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ATMItems.VIBRANIUM_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ATMModItems.ALLTHEMODIUM_TIER_UPGRADE), Ingredient.of(ATMItems.VIBRANIUM_INGOT.get()),
                        RecipeCategory.MISC, ATMModItems.VIBRANIUM_TIER_UPGRADE.get())
                .unlocks(getHasName(ATMItems.VIBRANIUM_INGOT.get()), has(ATMItems.VIBRANIUM_INGOT.get()))
                .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath("tbatmupg", "vibranium_tier_upgrade")));
        SmithingTransformRecipeBuilder.smithing(Ingredient.of(ATMItems.UNOBTAINIUM_SMITHING_TEMPLATE.get()),
                        Ingredient.of(ATMModItems.VIBRANIUM_TIER_UPGRADE), Ingredient.of(ATMItems.UNOBTAINIUM_INGOT.get()),
                        RecipeCategory.MISC, ATMModItems.UNOBTAINIUM_TIER_UPGRADE.get())
                .unlocks(getHasName(ATMItems.UNOBTAINIUM_INGOT.get()), has(ATMItems.UNOBTAINIUM_INGOT.get()))
                .save(output, ResourceKey.create(Registries.RECIPE, Identifier.fromNamespaceAndPath("tbatmupg", "unobtainium_tier_upgrade")));
    }

    public static class Runner extends RecipeProvider.Runner {
        public Runner(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        protected RecipeProvider createRecipeProvider(HolderLookup.Provider provider, RecipeOutput recipeOutput) {
            return new RecipeGenerator(provider, recipeOutput);
        }

        public String getName() {
            return "TB ATM Upgrade Recipes";
        }
    }
}
