package com.erix.creatorsword.datagen.recipes;

import com.erix.creatorsword.block.heavy_core_press.HeavyCorePressBlocks;
import com.erix.creatorsword.block.sword_pedestal.SwordPedestalBlocks;
import com.erix.creatorsword.item.capture_box.CaptureBoxItem;
import com.erix.creatorsword.item.chainsaw_axe.ChainsawAxeItem;
import com.erix.creatorsword.item.cogwheel_shield.CogwheelShieldItems;
import com.erix.creatorsword.item.creator_sword.CreatorSwordItems;
import com.erix.creatorsword.item.frogport_grapple.FrogportGrappleItem;
import com.erix.creatorsword.item.smithing_template.SmithingTemplateItems;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.AllItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Blocks;
import org.jetbrains.annotations.NotNull;

import java.util.concurrent.CompletableFuture;

public class CSRecipe extends RecipeProvider {
    public CSRecipe(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(@NotNull RecipeOutput recipeOutput) { // 有序合成
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, CogwheelShieldItems.COGWHEEL_SHIELD.get())
                .pattern("PSP")
                .pattern("PPP")
                .pattern(" P ")
                .define('P', ItemTags.PLANKS)
                .define('S', AllBlocks.SHAFT.get())
                .unlockedBy("has_andesite",has(AllBlocks.SHAFT))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ChainsawAxeItem.CHAINSAW_AXE)
                .pattern("A  ")
                .pattern("IA ")
                .pattern(" IS")
                .define('A', AllItems.ANDESITE_ALLOY)
                .define('I', AllItems.IRON_SHEET)
                .define('S', AllBlocks.SHAFT.get())
                .unlockedBy("has_iron_sheet",has(AllItems.IRON_SHEET))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, FrogportGrappleItem.FROGPORT_GRAPPLE.get())
                .pattern(" G ")
                .pattern(" F ")
                .pattern("SBS")
                .define('G', AllItems.GOGGLES)
                .define('F', AllBlocks.PACKAGE_FROGPORT.get())
                .define('S', Items.STRING)
                .define('B', Items.SLIME_BALL)
                .unlockedBy("has_package_frogport",has(AllBlocks.PACKAGE_FROGPORT))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, SwordPedestalBlocks.SWORD_PEDESTAL)
                .pattern(" D ")
                .pattern(" C ")
                .define('D', AllBlocks.DEPOT)
                .define('C', AllBlocks.COGWHEEL)
                .unlockedBy("has_andesite_casing",has(AllBlocks.ANDESITE_CASING))
                .save(recipeOutput, "creatorsword:sword_pedestal_from_depot");

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, SwordPedestalBlocks.SWORD_PEDESTAL)
                .pattern(" A ")
                .pattern(" B ")
                .pattern(" C ")
                .define('A', AllItems.ANDESITE_ALLOY)
                .define('B', AllBlocks.ANDESITE_CASING)
                .define('C', AllBlocks.COGWHEEL)
                .unlockedBy("has_andesite_casing",has(AllBlocks.ANDESITE_CASING))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, SwordPedestalBlocks.BRASS_SWORD_PEDESTAL)
                .pattern(" P ")
                .pattern(" S ")
                .pattern(" B ")
                .define('P', AllItems.PRECISION_MECHANISM)
                .define('S', SwordPedestalBlocks.SWORD_PEDESTAL)
                .define('B', AllBlocks.BRASS_CASING)
                .unlockedBy("has_precision_mechanism",has(AllItems.PRECISION_MECHANISM))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, HeavyCorePressBlocks.HEAVY_CORE_PRESS)
                .pattern(" B ")
                .pattern(" A ")
                .pattern(" H ")
                .define('B', Items.BREEZE_ROD)
                .define('A', AllBlocks.ANDESITE_CASING)
                .define('H', Blocks.HEAVY_CORE)
                .unlockedBy("has_precision_mechanism",has(AllItems.PRECISION_MECHANISM))
                .save(recipeOutput);

        ShapedRecipeBuilder.shaped(RecipeCategory.TOOLS, CaptureBoxItem.CAPTURE_BOX.get())
                .pattern(" C ")
                .pattern(" B ")
                .pattern(" C ")
                .define('C', AllItems.CARDBOARD)
                .define('B', Items.BARREL)
                .unlockedBy("has_barrel",has(Items.BARREL))
                .save(recipeOutput);

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.of(CreatorSwordItems.CREATOR_SWORD.get()),
                        Ingredient.of(Items.NETHERITE_INGOT),
                        RecipeCategory.COMBAT,
                        CreatorSwordItems.NETHERITE_CREATOR_SWORD.get()
                )
                .unlocks("has_netherite_ingot", has(Items.NETHERITE_INGOT))
                .save(recipeOutput, "netherite_creator_sword_smithing");

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(SmithingTemplateItems.CRIMSON_AFTERGLOW_SMITHING_TEMPLATE.get()),
                        Ingredient.of(CreatorSwordItems.NETHERITE_CREATOR_SWORD.get()),
                        Ingredient.of(AllItems.STURDY_SHEET.get()),
                        RecipeCategory.COMBAT,
                        CreatorSwordItems.CNY_CREATOR_SWORD.get()
                )
                .unlocks("has_crimson_afterglow_template",
                        has(SmithingTemplateItems.CRIMSON_AFTERGLOW_SMITHING_TEMPLATE.get()))
                .save(recipeOutput, "crimson_afterglow_smithing");

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(SmithingTemplateItems.TRIAL_SMITHING_TEMPLATE.get()),
                        Ingredient.of(CreatorSwordItems.NETHERITE_CREATOR_SWORD.get()),
                        Ingredient.of(AllItems.STURDY_SHEET.get()),
                        RecipeCategory.COMBAT,
                        CreatorSwordItems.TRIAL_CREATOR_SWORD.get()
                )
                .unlocks("has_trail_template",
                        has(SmithingTemplateItems.TRIAL_SMITHING_TEMPLATE.get()))
                .save(recipeOutput, "trial_smithing");

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(SmithingTemplateItems.TIDECREST_SMITHING_TEMPLATE.get()),
                        Ingredient.of(CreatorSwordItems.NETHERITE_CREATOR_SWORD.get()),
                        Ingredient.of(AllItems.STURDY_SHEET.get()),
                        RecipeCategory.COMBAT,
                        CreatorSwordItems.TIDECREST_CREATOR_SWORD.get()
                )
                .unlocks("has_tidecrest_template",
                        has(SmithingTemplateItems.TIDECREST_SMITHING_TEMPLATE.get()))
                .save(recipeOutput, "tidecrest_smithing");
    }
}
