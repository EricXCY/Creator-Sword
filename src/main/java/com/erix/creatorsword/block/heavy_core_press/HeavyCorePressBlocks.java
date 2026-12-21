package com.erix.creatorsword.block.heavy_core_press;

import com.erix.creatorsword.CreatorSword;
import com.simibubi.create.AllBlocks;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.data.SharedProperties;
import com.simibubi.create.api.stress.BlockStressValues;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.providers.loot.RegistrateBlockLootTables;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.neoforge.client.model.generators.ModelFile;

import static com.simibubi.create.foundation.data.TagGen.axeOrPickaxe;

public class HeavyCorePressBlocks {
    private static final CreateRegistrate REGISTRATE = CreatorSword.registrate();

    public static final BlockEntry<HeavyCorePressBlock> HEAVY_CORE_PRESS =
            REGISTRATE.block("heavy_core_press", HeavyCorePressBlock::new)
                    .initialProperties(SharedProperties::stone)
                    .properties(BlockBehaviour.Properties::noOcclusion)
                    .transform(axeOrPickaxe())
                    .onRegister(block -> BlockStressValues.IMPACTS.register(block,
                            () -> 4.0 * BlockStressValues.getImpact(AllBlocks.MECHANICAL_PRESS.get())))
                    .setData(ProviderType.LANG, NonNullBiConsumer.noop())
                    .blockstate((c, p) -> p.horizontalBlock(c.getEntry(), new ModelFile.UncheckedModelFile(
                            ResourceLocation.fromNamespaceAndPath("create", "block/mechanical_press/block"))))
                    .loot(RegistrateBlockLootTables::dropSelf)
                    .item()
                    .removeTab(CreativeModeTabs.SEARCH)
                    .model((c, p) -> p.withExistingParent(c.getName(), p.modLoc("block/heavy_core_press/item")))
                    .build()
                    .register();

    public static final BlockEntityEntry<HeavyCorePressBlockEntity> HEAVY_CORE_PRESS_ENTITY =
            REGISTRATE.blockEntity("heavy_core_press", HeavyCorePressBlockEntity::new)
                    .visual(() -> HeavyCorePressVisual::new)
                    .validBlocks(HEAVY_CORE_PRESS)
                    .renderer(() -> HeavyCorePressRenderer::new)
                    .register();

    public static void register() {
    }
}
