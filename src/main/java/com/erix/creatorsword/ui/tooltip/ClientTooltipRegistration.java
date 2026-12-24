package com.erix.creatorsword.ui.tooltip;

import com.erix.creatorsword.item.CSItems;
import com.erix.creatorsword.item.capture_box.CaptureBoxItem;
import com.erix.creatorsword.item.chainsaw_axe.ChainsawAxeItem;
import com.erix.creatorsword.item.cogwheel_shield.CogwheelShieldItems;
import com.erix.creatorsword.item.creator_sword.CreatorSwordItems;
import com.erix.creatorsword.item.flywheel_mace.FlywheelMaceItem;
import com.erix.creatorsword.item.frogport_grapple.FrogportGrappleItem;
import com.erix.creatorsword.item.incomplete_creator_sword.IncompleteCreatorSwordItems;
import com.erix.creatorsword.item.smithing_template.SmithingTemplateItems;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.erix.creatorsword.block.heavy_core_press.HeavyCorePressBlocks;
import com.erix.creatorsword.block.sword_pedestal.SwordPedestalBlocks;
import com.simibubi.create.foundation.item.TooltipModifier;
import net.createmod.catnip.lang.FontHelper.Palette;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterClientTooltipComponentFactoriesEvent;

import java.util.List;
import java.util.function.Supplier;

@EventBusSubscriber(modid = "creatorsword", value = Dist.CLIENT)
public class ClientTooltipRegistration {

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            TooltipModifier.REGISTRY.register(HeavyCorePressBlocks.HEAVY_CORE_PRESS.asItem(),
                    new KineticStats(HeavyCorePressBlocks.HEAVY_CORE_PRESS.get()));
            TooltipModifier.REGISTRY.register(SwordPedestalBlocks.SWORD_PEDESTAL.asItem(),
                    new SwordPedestalTooltipModifier());
            TooltipModifier.REGISTRY.register(SwordPedestalBlocks.BRASS_SWORD_PEDESTAL.asItem(),
                    new SwordPedestalTooltipModifier());
            registerCreateTooltip(CogwheelShieldItems.COGWHEEL_SHIELD.get());
            registerCreateTooltip(ChainsawAxeItem.CHAINSAW_AXE.asItem());
            registerCreateTooltip(FlywheelMaceItem.FLYWHEEL_MACE.get());
            TooltipModifier.REGISTRY.register(CaptureBoxItem.CAPTURE_BOX.get(),
                    new CaptureBoxTooltipModifier(CaptureBoxItem.CAPTURE_BOX.get()));
            registerCreateTooltips(CreatorSwordItems.CREATOR_SWORDS);
            registerCreateTooltip(IncompleteCreatorSwordItems.INCOMPLETE_CREATOR_SWORD.get());
            registerCreateTooltip(IncompleteCreatorSwordItems.INCOMPLETE_NETHERITE_CREATOR_SWORD.get());
            TooltipModifier.REGISTRY.register(FrogportGrappleItem.FROGPORT_GRAPPLE.get(),
                    new FrogportGrappleTooltipModifier(FrogportGrappleItem.FROGPORT_GRAPPLE.get()));
            for (Supplier<? extends Item> template : SmithingTemplateItems.CSTEMPLATES) {
                TooltipModifier.REGISTRY.register(template.get(), new TemplateTooltipModifier(template.get()));
            }
            registerCreateTooltip(CSItems.PRECISION_TRIAL_KEY.get());
            registerCreateTooltip(CSItems.PRECISION_OMINOUS_TRIAL_KEY.get());
            TooltipModifier.REGISTRY.register(Items.ENCHANTED_BOOK, new EnchantedBookTooltipModifier());
        });
    }

    private static void registerCreateTooltips(List<? extends Supplier<? extends Item>> items) {
        for (Supplier<? extends Item> item : items) {
            registerCreateTooltip(item.get());
        }
    }

    private static void registerCreateTooltip(Item item) {
        TooltipModifier base = new ItemDescription.Modifier(item, Palette.STANDARD_CREATE);
        TooltipModifier.REGISTRY.register(item, base);
    }

    @SubscribeEvent
    public static void registerPaletteReload(net.neoforged.neoforge.client.event.RegisterClientReloadListenersEvent event) {
        event.registerReloadListener((net.minecraft.server.packs.resources.ResourceManagerReloadListener)
                manager -> TextureTooltipColors.reload());
    }

    @SubscribeEvent
    public static void registerTooltipFactories(RegisterClientTooltipComponentFactoriesEvent event) {
        event.register(CaptureBoxTooltip.class,
                t -> new CaptureBoxTooltipClient(t.getEntityTypeId(), t.getEntityNbt()));
    }
}
