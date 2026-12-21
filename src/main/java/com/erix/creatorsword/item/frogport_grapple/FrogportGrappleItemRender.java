package com.erix.creatorsword.item.frogport_grapple;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModel;
import com.simibubi.create.foundation.item.render.CustomRenderedItemModelRenderer;
import com.simibubi.create.foundation.item.render.PartialItemModelRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.HumanoidArm;
import net.minecraft.core.component.DataComponents;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.component.CustomData;

public class FrogportGrappleItemRender extends CustomRenderedItemModelRenderer {

    private static final PartialModel BODY = PartialModel.of(
            ResourceLocation.fromNamespaceAndPath("creatorsword", "item/frogport_grapple/body")
    );
    private static final PartialModel HEAD_GOGGLES = PartialModel.of(
            ResourceLocation.fromNamespaceAndPath("creatorsword", "item/frogport_grapple/head_goggles")
    );

    @Override
    protected void render(ItemStack stack,
                          CustomRenderedItemModel model,
                          PartialItemModelRenderer renderer,
                          ItemDisplayContext transformType,
                          PoseStack ms,
                          MultiBufferSource buffer,
                          int light,
                          int overlay) {

        var mc = Minecraft.getInstance();
        if (transformType.firstPerson() && mc.player != null) {
            boolean right = transformType == ItemDisplayContext.FIRST_PERSON_RIGHT_HAND;
            boolean main = right == (mc.player.getMainArm() == HumanoidArm.RIGHT);
            stack = mc.player.getItemInHand(main ? InteractionHand.MAIN_HAND : InteractionHand.OFF_HAND);
        }
        var tag = stack.getOrDefault(DataComponents.CUSTOM_DATA, CustomData.EMPTY).copyTag();
        float partialTick = mc.getTimer().getGameTimeDeltaPartialTick(false);
        float progress = tag.getBoolean(FrogportGrappleItem.KEY_HOOKED)
                ? Mth.lerp(partialTick, tag.getFloat(FrogportGrappleItem.KEY_PROGRESS_PREV),
                        tag.getFloat(FrogportGrappleItem.KEY_PROGRESS)) : 0f;
        float headPitch = 40f * progress;

        ms.pushPose();

        if (transformType == ItemDisplayContext.NONE) {
            ms.scale(0.5f, 0.5f, 0.5f);
        }

        renderer.render(BODY.get(), light);

        float px = 8f / 16f;
        float py = -3f / 16f;
        float pz = 5f / 16f;

        ms.pushPose();
        ms.translate(px, py, pz);
        ms.mulPose(Axis.XP.rotationDegrees(headPitch));
        ms.translate(-px, -py, -pz);
        renderer.render(HEAD_GOGGLES.get(), light);
        ms.popPose();

        if (progress > 0 && mc.player != null && stack.getItem() instanceof FrogportGrappleItem) {
            boolean thirdPerson = transformType == ItemDisplayContext.THIRD_PERSON_RIGHT_HAND
                    || transformType == ItemDisplayContext.THIRD_PERSON_LEFT_HAND;
            if (transformType.firstPerson() || (thirdPerson && !mc.options.getCameraType().isFirstPerson()
                    && (stack == mc.player.getMainHandItem() || stack == mc.player.getOffhandItem()))) {
                FrogportGrappleTongueRenderer.render(ms, buffer, tag, partialTick, progress, transformType.firstPerson());
            }
        }
        ms.popPose();
    }
}
