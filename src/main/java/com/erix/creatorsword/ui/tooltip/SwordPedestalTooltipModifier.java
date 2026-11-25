package com.erix.creatorsword.ui.tooltip;

import com.erix.creatorsword.block.sword_pedestal.SwordPedestalBlockEntity;
import com.erix.creatorsword.config.CreatorSwordConfigs;
import com.simibubi.create.content.equipment.goggles.GogglesItem;
import com.simibubi.create.content.kinetics.base.IRotate.StressImpact;
import com.simibubi.create.foundation.item.TooltipHelper;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.simibubi.create.foundation.utility.CreateLang;
import com.simibubi.create.infrastructure.config.AllConfigs;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.CommonComponents;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

public final class SwordPedestalTooltipModifier implements TooltipModifier {
    @Override
    public void modify(ItemTooltipEvent context) {
        if (!StressImpact.isEnabled()) return;
        var config = CreatorSwordConfigs.server().swordPedestal;
        int maximum = Math.max(Math.max(config.lowest.get(), config.low.get()),
                Math.max(config.medium.get(), Math.max(config.high.get(), config.highest.get())));
        if (maximum <= 0) return;

        double capacity = maximum / (double) SwordPedestalBlockEntity.RPM;
        var kinetics = AllConfigs.server().kinetics;
        int tier = capacity >= kinetics.highCapacity.get() ? 2
                : capacity >= kinetics.mediumCapacity.get() ? 1 : 0;
        var color = StressImpact.values()[2 - tier].getAbsoluteColor();
        var tooltip = context.getToolTip();
        tooltip.add(CommonComponents.EMPTY);
        CreateLang.translate("tooltip.capacityProvided").style(ChatFormatting.GRAY).addTo(tooltip);
        var line = CreateLang.text(TooltipHelper.makeProgressBar(3, tier + 1)).style(color);
        if (context.getEntity() != null && GogglesItem.isWearingGoggles(context.getEntity())) {
            line.add(CreateLang.translate("tooltip.up_to",
                    CreateLang.number(maximum).translate("generic.unit.stress").component()));
        } else {
            line.translate("tooltip.capacityProvided." + new String[]{"low", "medium", "high"}[tier]);
        }
        line.addTo(tooltip);
    }
}
