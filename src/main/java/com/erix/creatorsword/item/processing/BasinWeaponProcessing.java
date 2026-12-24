package com.erix.creatorsword.item.processing;

import com.simibubi.create.AllRecipeTypes;
import com.simibubi.create.content.kinetics.crafter.MechanicalCraftingRecipe;
import com.simibubi.create.content.kinetics.press.MechanicalPressBlockEntity;
import com.simibubi.create.content.processing.basin.BasinBlockEntity;
import com.simibubi.create.content.processing.basin.BasinRecipe;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.phys.Vec3;

final class BasinWeaponProcessing {
    private static final int MAX_BASIN_OPERATIONS = 256;
    private BasinWeaponProcessing() {}

    static boolean process(BasinBlockEntity basin, boolean execute) {
        var level = basin.getLevel();
        if (level == null) return false;

        boolean changed = false;
        var recipe = BasinPressRecipeCache.get(level.getRecipeManager()).stream()
                .filter(r -> BasinRecipe.match(basin, r.value())).findFirst();
        if (recipe.isEmpty()) return false;
        if (!execute) return true;
        for (int i = 0; i < MAX_BASIN_OPERATIONS; i++) {
            if (!BasinRecipe.match(basin, recipe.get().value())
                    || !BasinRecipe.apply(basin, recipe.get().value())) break;
            changed = true;
        }
        if (changed) {
            if (level instanceof ServerLevel server)
                WeaponRecipeProcessing.spawnProcessingParticles(server, ProcessingKind.PRESS,
                        Vec3.atCenterOf(basin.getBlockPos()).add(0, .5, 0),
                        recipe.get().value().getResultItem(level.registryAccess()));
            basin.notifyChangeOfContents();
            basin.notifyUpdate();
        }
        return changed;
    }

    static boolean isBasinPressRecipe(RecipeHolder<?> holder) {
        Recipe<?> recipe = holder.value();
        return recipe.getType() == AllRecipeTypes.COMPACTING.getType()
                || recipe instanceof CraftingRecipe && !(recipe instanceof MechanicalCraftingRecipe)
                && MechanicalPressBlockEntity.canCompress(recipe) && !AllRecipeTypes.shouldIgnoreInAutomation(holder);
    }
}
