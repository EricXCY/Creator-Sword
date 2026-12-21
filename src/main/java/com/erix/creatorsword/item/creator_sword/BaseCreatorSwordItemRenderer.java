package com.erix.creatorsword.item.creator_sword;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.foundation.blockEntity.behaviour.scrollValue.ScrollValueHandler;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModel;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer;
import com.simibubi.create.foundation.item.render.PartialItemModelRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.createmod.catnip.animation.AnimationTickHolder;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

public class BaseCreatorSwordItemRenderer extends CustomRenderedItemModelRenderer {
    private final PartialModel swordModel;
    private final PartialModel gearModel;

    public BaseCreatorSwordItemRenderer(BaseCreatorSwordItem item) {
        this.swordModel = PartialModel.of(item.getSwordModelLocation());
        this.gearModel = PartialModel.of(item.getGearModelLocation());
    }

    @Override
    protected void render(ItemStack stack, CustomRenderedItemModel model, PartialItemModelRenderer renderer,
                          ItemDisplayContext transformType, PoseStack ms,
                          MultiBufferSource buffer, int light, int overlay) {
        float rotationAngle = ScrollValueHandler.getScroll(AnimationTickHolder.getPartialTicks());

        renderer.render(swordModel.get(), light);

        ms.pushPose();
        ms.mulPose(Axis.YP.rotationDegrees(rotationAngle));
        renderer.render(gearModel.get(), light);
        ms.popPose();
    }
}