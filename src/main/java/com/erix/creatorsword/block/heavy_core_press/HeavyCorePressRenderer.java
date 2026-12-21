package com.erix.creatorsword.block.heavy_core_press;

import com.erix.creatorsword.CreatorSword;
import com.mojang.blaze3d.vertex.PoseStack;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityRenderer;
import dev.engine_room.flywheel.lib.model.baked.PartialModel;
import dev.engine_room.flywheel.api.visualization.VisualizationManager;
import net.createmod.catnip.render.CachedBuffers;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import org.jetbrains.annotations.NotNull;

public class HeavyCorePressRenderer extends KineticBlockEntityRenderer<HeavyCorePressBlockEntity> {
    static final PartialModel HEAD =
            PartialModel.of(CreatorSword.asResource("block/heavy_core_press/head"));

    public static void registerModels() {
        // Initialize the partial model before the first resource reload bakes models.
    }

    public HeavyCorePressRenderer(BlockEntityRendererProvider.Context context) {
        super(context);
    }

    @Override
    public boolean shouldRenderOffScreen(@NotNull HeavyCorePressBlockEntity be) {
        return true;
    }

    @Override
    protected void renderSafe(HeavyCorePressBlockEntity be, float partialTicks, PoseStack pose,
                              MultiBufferSource buffers, int light, int overlay) {
        if (VisualizationManager.supportsVisualization(be.getLevel())) return;
        var state = be.getBlockState();
        var target = buffers.getBuffer(RenderType.solid());
        renderRotatingBuffer(be, CachedBuffers.block(shaft(getRotationAxisOf(be))), pose, target, light);
        var pressing = be.getPressingBehaviour();
        float offset = pressing.getRenderedHeadOffset(partialTicks) * pressing.mode.headOffset;
        CachedBuffers.partialFacing(HEAD, state, state.getValue(BlockStateProperties.HORIZONTAL_FACING))
                .translate(0, -offset, 0).light(light).renderInto(pose, target);
    }
}
