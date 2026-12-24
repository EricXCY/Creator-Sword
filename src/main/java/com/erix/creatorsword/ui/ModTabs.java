package com.erix.creatorsword.ui;

import com.erix.creatorsword.block.sword_pedestal.SwordPedestalBlocks;
import com.erix.creatorsword.block.heavy_core_press.HeavyCorePressBlocks;
import com.erix.creatorsword.item.CSItems;
import com.erix.creatorsword.item.capture_box.CaptureBoxItem;
import com.erix.creatorsword.item.chainsaw_axe.ChainsawAxeItem;
import com.erix.creatorsword.item.cogwheel_shield.CogwheelShieldItems;
import com.erix.creatorsword.item.creator_sword.CreatorSwordItems;
import com.erix.creatorsword.item.flywheel_mace.FlywheelMaceItem;
import com.erix.creatorsword.item.frogport_grapple.FrogportGrappleItem;
import com.erix.creatorsword.item.smithing_template.SmithingTemplateItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import static com.erix.creatorsword.CreatorSword.MODID;
import static com.simibubi.create.AllCreativeModeTabs.BASE_CREATIVE_TAB;

public class ModTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);
    
    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> CREATOR_SWORD =
            CREATIVE_TABS.register("creator_sword", ()-> CreativeModeTab.builder()
                    .withTabsBefore(BASE_CREATIVE_TAB.getKey())
                    .title(Component.translatable("itemGroup.creatorsword"))
                    .icon(()-> CreatorSwordItems.NETHERITE_CREATOR_SWORD.get().getDefaultInstance())
                    .displayItems((Parameters, Output) -> {
                        Output.accept(CreatorSwordItems.CREATOR_SWORD.get());
                        Output.accept(CreatorSwordItems.NETHERITE_CREATOR_SWORD.get());
                        Output.accept(CreatorSwordItems.TRIAL_CREATOR_SWORD.get());
                        Output.accept(CreatorSwordItems.TIDECREST_CREATOR_SWORD.get());
                        Output.accept(CreatorSwordItems.CNY_CREATOR_SWORD.get());
                        Output.accept(CreatorSwordItems.WISPFIRE_CREATOR_SWORD.get());
                        Output.accept(CreatorSwordItems.INFERNO_CREATOR_SWORD.get());
                        Output.accept(ChainsawAxeItem.CHAINSAW_AXE.get());
                        Output.accept(FlywheelMaceItem.FLYWHEEL_MACE.get());
                        Output.accept(CogwheelShieldItems.COGWHEEL_SHIELD.get());
                        Output.accept(FrogportGrappleItem.FROGPORT_GRAPPLE.get());
                        Output.accept(CaptureBoxItem.CAPTURE_BOX.get());

                        Output.accept(SwordPedestalBlocks.SWORD_PEDESTAL.get());
                        Output.accept(SwordPedestalBlocks.BRASS_SWORD_PEDESTAL.get());
                        Output.accept(HeavyCorePressBlocks.HEAVY_CORE_PRESS.get());

                        Output.accept(SmithingTemplateItems.TRIAL_SMITHING_TEMPLATE.get());
                        Output.accept(SmithingTemplateItems.TIDECREST_SMITHING_TEMPLATE.get());
                        Output.accept(SmithingTemplateItems.CRIMSON_AFTERGLOW_SMITHING_TEMPLATE.get());

                        Output.accept(CSItems.TRIAL_KEY_DIE.get());
                        Output.accept(CSItems.OMINOUS_TRIAL_KEY_DIE.get());
                        Output.accept(CSItems.PRECISION_TRIAL_KEY.get());
                        Output.accept(CSItems.PRECISION_OMINOUS_TRIAL_KEY.get());
                    }).build());
}