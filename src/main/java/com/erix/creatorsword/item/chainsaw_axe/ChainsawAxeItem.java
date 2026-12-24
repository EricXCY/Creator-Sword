package com.erix.creatorsword.item.chainsaw_axe;

import com.erix.creatorsword.CreatorSword;
import com.simibubi.create.AllItems;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Tiers;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import org.jetbrains.annotations.NotNull;

public class ChainsawAxeItem extends AxeItem {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(CreatorSword.MODID);
    public static final DeferredItem<ChainsawAxeItem> CHAINSAW_AXE =
            ITEMS.registerItem("chainsaw_axe", ChainsawAxeItem::new);

    public ChainsawAxeItem(Properties properties) {
        super(Tiers.IRON, properties.attributes(AxeItem.createAttributes(Tiers.IRON, 5.5F, -3.0F)));
    }

    @Override
    public boolean isValidRepairItem(@NotNull ItemStack toRepair, ItemStack repair) {
        return repair.is(AllItems.IRON_SHEET);
    }
}