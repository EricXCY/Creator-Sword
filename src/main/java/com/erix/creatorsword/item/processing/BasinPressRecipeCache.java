package com.erix.creatorsword.item.processing;

import com.erix.creatorsword.CreatorSword;
import com.simibubi.create.infrastructure.config.AllConfigs;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.TagsUpdatedEvent;

import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

@EventBusSubscriber(modid = CreatorSword.MODID)
public final class BasinPressRecipeCache {
    private static final Map<RecipeManager, Entry> CACHE = new WeakHashMap<>();
    private static final Comparator<RecipeHolder<?>> ORDER = Comparator
            .<RecipeHolder<?>>comparingInt(recipe -> -recipe.value().getIngredients().size())
            .thenComparing(recipe -> recipe.id().toString());

    private BasinPressRecipeCache() {}

    static synchronized List<RecipeHolder<?>> get(RecipeManager manager) {
        var snapshot = manager.getRecipes();
        boolean shaped = AllConfigs.server().recipes.allowShapedSquareInPress.get();
        var entry = CACHE.get(manager);
        if (entry == null || entry.snapshot() != snapshot || entry.shaped() != shaped) {
            var candidates = snapshot.stream()
                    .filter(BasinWeaponProcessing::isBasinPressRecipe)
                    .sorted(ORDER)
                    .toList();
            entry = new Entry(snapshot, shaped, candidates);
            CACHE.put(manager, entry);
        }
        return entry.candidates();
    }

    @SubscribeEvent
    public static synchronized void onTagsUpdated(TagsUpdatedEvent event) {
        CACHE.clear();
    }

    private record Entry(Collection<RecipeHolder<?>> snapshot, boolean shaped,
                         List<RecipeHolder<?>> candidates) {}
}
