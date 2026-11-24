package com.erix.creatorsword.block.sword_pedestal;

import com.erix.creatorsword.CreatorSword;
import com.erix.creatorsword.config.CreatorSwordConfigs;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class SwordPedestalTags {
    public static final TagKey<Item> LOWEST = tier("lowest");
    public static final TagKey<Item> LOW = tier("low");
    public static final TagKey<Item> MEDIUM = tier("medium");
    public static final TagKey<Item> HIGH = tier("high");
    public static final TagKey<Item> HIGHEST = tier("highest");

    public static boolean accepts(ItemStack stack) {
        return !stack.isEmpty() && (stack.is(LOWEST) || stack.is(LOW) || stack.is(MEDIUM)
                || stack.is(HIGH) || stack.is(HIGHEST));
    }

    public static int capacityFor(ItemStack stack) {
        if (stack.isEmpty()) return 0;
        var config = CreatorSwordConfigs.server().swordPedestal;
        if (stack.is(HIGHEST)) return config.highest.get();
        if (stack.is(HIGH)) return config.high.get();
        if (stack.is(MEDIUM)) return config.medium.get();
        if (stack.is(LOW)) return config.low.get();
        if (stack.is(LOWEST)) return config.lowest.get();
        return 0;
    }

    private static TagKey<Item> tier(String name) {
        return TagKey.create(Registries.ITEM, CreatorSword.asResource("sword_pedestal/" + name));
    }
    private SwordPedestalTags() {}
}
