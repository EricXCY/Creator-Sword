package com.erix.creatorsword.datagen.tags;

import com.erix.creatorsword.CreatorSword;
import com.erix.creatorsword.block.sword_pedestal.SwordPedestalTags;
import com.simibubi.create.content.equipment.wrench.WrenchItem;
import com.erix.creatorsword.item.chainsaw_axe.ChainsawAxeItem;
import com.erix.creatorsword.item.cogwheel_shield.CogwheelShieldItems;
import com.erix.creatorsword.item.creator_sword.CreatorSwordItems;
import com.erix.creatorsword.item.flywheel_mace.FlywheelMaceItem;
import com.erix.creatorsword.item.frogport_grapple.FrogportGrappleItem;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import org.jetbrains.annotations.NotNull;

import javax.annotation.Nullable;
import java.util.List;
import java.util.concurrent.CompletableFuture;
import java.util.function.Supplier;

public class CSItemTag extends ItemTagsProvider {
    public static final TagKey<Item> ENCHANTABLE_PNEUMATIC_BOOST =
            createTagKey("pneumatic_boost");
    public static final TagKey<Item> ENCHANTABLE_OVERDRIVE =
            createTagKey("overdrive");
    public static final TagKey<Item> ENCHANTABLE_INERTIAL_CHARGE =
            createTagKey("inertial_charge");
    public static final TagKey<Item> ENCHANTABLE_RELAY_IMPACT =
            createTagKey("relay_impact");
    public static final TagKey<Item> ENCHANTABLE_REBOUND =
            createTagKey("rebound");
    public static final TagKey<Item> ENCHANTABLE_STURDY =
            createTagKey("sturdy");
    public static final TagKey<Item> ENCHANTABLE_STICKY_TONGUE =
            createTagKey("sticky_tongue");

    private static TagKey<Item> createTagKey(String name) {
        return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(CreatorSword.MODID, name));
    }

    public CSItemTag(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider,
                     CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, CreatorSword.MODID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.@NotNull Provider provider) {
        addAll(tag(ItemTags.SWORDS), CreatorSwordItems.CREATOR_SWORDS);
        tag(ItemTags.AXES).add(ChainsawAxeItem.CHAINSAW_AXE.get());
        tag(Tags.Items.MELEE_WEAPON_TOOLS).add(ChainsawAxeItem.CHAINSAW_AXE.get());
        addAll(tag(Tags.Items.MELEE_WEAPON_TOOLS), CreatorSwordItems.CREATOR_SWORDS);
        addAll(tag(Tags.Items.TOOLS_WRENCH), CreatorSwordItems.CREATOR_SWORDS);
        var pedestalWrenches = tag(SwordPedestalTags.LOWEST);
        for (Item item : BuiltInRegistries.ITEM) {
            if (item instanceof WrenchItem) {
                pedestalWrenches.addOptional(BuiltInRegistries.ITEM.getKey(item));
            }
        }
        tag(SwordPedestalTags.LOW).add(CreatorSwordItems.CREATOR_SWORD.get());
        tag(SwordPedestalTags.MEDIUM).add(CreatorSwordItems.NETHERITE_CREATOR_SWORD.get());
        tag(SwordPedestalTags.HIGH).add(
                CreatorSwordItems.CNY_CREATOR_SWORD.get(),
                CreatorSwordItems.TRIAL_CREATOR_SWORD.get(),
                CreatorSwordItems.TIDECREST_CREATOR_SWORD.get(),
                CreatorSwordItems.WISPFIRE_CREATOR_SWORD.get(),
                CreatorSwordItems.INFERNO_CREATOR_SWORD.get());
        tag(SwordPedestalTags.HIGHEST);
        tag(Tags.Items.TOOLS).add(
                FrogportGrappleItem.FROGPORT_GRAPPLE.get());
        tag(Tags.Items.TOOLS_SHIELD).add(
                CogwheelShieldItems.COGWHEEL_SHIELD.get());
        tag(Tags.Items.TOOLS_MACE).add(
                FlywheelMaceItem.FLYWHEEL_MACE.get());
        tag(ItemTags.VANISHING_ENCHANTABLE).add(
                CogwheelShieldItems.COGWHEEL_SHIELD.get(),
                FrogportGrappleItem.FROGPORT_GRAPPLE.get(),
                FlywheelMaceItem.FLYWHEEL_MACE.get());
        tag(ItemTags.DURABILITY_ENCHANTABLE).add(
                CogwheelShieldItems.COGWHEEL_SHIELD.get(),
                FrogportGrappleItem.FROGPORT_GRAPPLE.get(),
                FlywheelMaceItem.FLYWHEEL_MACE.get());

        tag(ItemTags.MACE_ENCHANTABLE).add(FlywheelMaceItem.FLYWHEEL_MACE.get());
        tag(ItemTags.WEAPON_ENCHANTABLE).add(FlywheelMaceItem.FLYWHEEL_MACE.get());
        tag(ItemTags.DECORATED_POT_INGREDIENTS).add(FlywheelMaceItem.FLYWHEEL_MACE.get());
        tag(ItemTags.FIRE_ASPECT_ENCHANTABLE).add(FlywheelMaceItem.FLYWHEEL_MACE.get());
        tag(Tags.Items.MELEE_WEAPON_TOOLS).add(FlywheelMaceItem.FLYWHEEL_MACE.get());
        tag(ENCHANTABLE_OVERDRIVE).add(CogwheelShieldItems.COGWHEEL_SHIELD.get());
        tag(ENCHANTABLE_OVERDRIVE).add(FlywheelMaceItem.FLYWHEEL_MACE.get());
        tag(ENCHANTABLE_INERTIAL_CHARGE).add(FlywheelMaceItem.FLYWHEEL_MACE.get());
        tag(ENCHANTABLE_RELAY_IMPACT).add(FlywheelMaceItem.FLYWHEEL_MACE.get());
        tag(ENCHANTABLE_RELAY_IMPACT).add(CogwheelShieldItems.COGWHEEL_SHIELD.get());
        tag(ENCHANTABLE_REBOUND).add(CogwheelShieldItems.COGWHEEL_SHIELD.get());
        tag(ENCHANTABLE_PNEUMATIC_BOOST).add(key(CogwheelShieldItems.COGWHEEL_SHIELD.get()));
        tag(ENCHANTABLE_PNEUMATIC_BOOST).add(key(FlywheelMaceItem.FLYWHEEL_MACE.get()));
        addAll(tag(ENCHANTABLE_PNEUMATIC_BOOST), CreatorSwordItems.CREATOR_SWORDS);
        tag(ENCHANTABLE_STURDY).addTag(ItemTags.DURABILITY_ENCHANTABLE);
        tag(ENCHANTABLE_STICKY_TONGUE).add(FrogportGrappleItem.FROGPORT_GRAPPLE.get());
    }

    private static void addAll(TagsProvider.TagAppender<Item> tag,
                               List<? extends Supplier<? extends Item>> items) {
        for (Supplier<? extends Item> supplier : items) {
            tag.add(key(supplier.get()));
        }
    }

    private static ResourceKey<Item> key(Item item) {
        return BuiltInRegistries.ITEM.getResourceKey(item)
                .orElseThrow(() -> new IllegalStateException("Item is not registered: " + item));
    }
}
