package com.erix.creatorsword.item.processing;

import com.erix.creatorsword.item.creator_sword.CNYCreatorSwordItem;
import com.erix.creatorsword.item.creator_sword.InfernoCreatorSwordItem;
import com.erix.creatorsword.item.creator_sword.TrialCreatorSwordItem;
import com.erix.creatorsword.item.creator_sword.TidecrestCreatorSwordItem;
import com.erix.creatorsword.item.creator_sword.WispfireCreatorSwordItem;
import com.erix.creatorsword.item.flywheel_mace.FlywheelMaceItem;
import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.content.kinetics.press.PressingRecipe;
import com.simibubi.create.content.processing.sequenced.SequencedAssemblyRecipe;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.crafting.SingleRecipeInput;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import java.util.Optional;

public enum ProcessingKind {
    PRESS(SoundEvents.ANVIL_LAND), SMOKE(SoundEvents.FIRE_EXTINGUISH),
    POLISH(SoundEvents.GRINDSTONE_USE), WASH(SoundEvents.GENERIC_SPLASH),
    HAUNT(SoundEvents.SOUL_ESCAPE.value()), BLAST(SoundEvents.FIRECHARGE_USE);

    public final SoundEvent sound;

    ProcessingKind(SoundEvent sound) { this.sound = sound; }

    public boolean usesAttack() { return this == PRESS; }

    public static ProcessingKind of(ItemStack tool) {
        return switch (tool.getItem()) {
            case FlywheelMaceItem mace -> PRESS;
            case CNYCreatorSwordItem sword -> SMOKE;
            case TrialCreatorSwordItem sword -> POLISH;
            case TidecrestCreatorSwordItem sword -> WASH;
            case WispfireCreatorSwordItem sword -> HAUNT;
            case InfernoCreatorSwordItem sword -> BLAST;
            default -> null;
        };
    }

    public Optional<? extends RecipeHolder<?>> findRecipe(Player player, ItemStack stack) {
        var input = new SingleRecipeInput(stack);
        return switch (this) {
            case PRESS -> pressingRecipe(player, stack);
            case SMOKE -> player.level().getRecipeManager().getRecipeFor(RecipeType.SMOKING, input, player.level());
            case POLISH -> AllRecipeTypes.SANDPAPER_POLISHING.find(input, player.level());
            case WASH -> AllRecipeTypes.SPLASHING.find(input, player.level());
            case HAUNT -> AllRecipeTypes.HAUNTING.find(input, player.level());
            case BLAST -> blastingRecipe(player, input);
        };
    }

    private static Optional<? extends RecipeHolder<?>> blastingRecipe(Player player, SingleRecipeInput input) {
        var level = player.level();
        var recipes = level.getRecipeManager();
        Optional<? extends RecipeHolder<? extends AbstractCookingRecipe>> recipe =
                recipes.getRecipeFor(RecipeType.SMELTING, input, level);
        if (recipe.isEmpty()) recipe = recipes.getRecipeFor(RecipeType.BLASTING, input, level);
        if (recipe.isEmpty()) return Optional.empty();

        var smoking = recipes.getRecipeFor(RecipeType.SMOKING, input, level);
        var registries = level.registryAccess();
        if (smoking.isPresent() && ItemStack.isSameItem(smoking.get().value().getResultItem(registries),
                recipe.get().value().getResultItem(registries))) return Optional.empty();
        return recipe;
    }

    private static Optional<RecipeHolder<PressingRecipe>> pressingRecipe(Player player, ItemStack stack) {
        var assembly = SequencedAssemblyRecipe.getRecipe(player.level(), stack,
                AllRecipeTypes.PRESSING.getType(), PressingRecipe.class);
        return assembly.isPresent() ? assembly : AllRecipeTypes.PRESSING.find(new SingleRecipeInput(stack), player.level());
    }

}
