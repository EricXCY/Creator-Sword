package com.erix.creatorsword.block.heavy_core_press;

import com.mojang.math.Axis;
import com.simibubi.create.content.kinetics.base.ShaftVisual;
import dev.engine_room.flywheel.api.instance.Instance;
import dev.engine_room.flywheel.api.visual.DynamicVisual;
import dev.engine_room.flywheel.api.visualization.VisualizationContext;
import dev.engine_room.flywheel.lib.instance.InstanceTypes;
import dev.engine_room.flywheel.lib.instance.OrientedInstance;
import dev.engine_room.flywheel.lib.model.Models;
import dev.engine_room.flywheel.lib.visual.SimpleDynamicVisual;
import net.createmod.catnip.math.AngleHelper;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.function.Consumer;

public class HeavyCorePressVisual extends ShaftVisual<HeavyCorePressBlockEntity> implements SimpleDynamicVisual {
    private final OrientedInstance head;

    public HeavyCorePressVisual(VisualizationContext context, HeavyCorePressBlockEntity blockEntity, float partialTick) {
        super(context, blockEntity, partialTick);
        head = instancerProvider().instancer(InstanceTypes.ORIENTED, Models.partial(HeavyCorePressRenderer.HEAD))
                .createInstance();
        head.rotation(Axis.YP.rotationDegrees(AngleHelper.horizontalAngle(
                blockState.getValue(BlockStateProperties.HORIZONTAL_FACING))));
        transformHead(partialTick);
    }

    @Override
    public void beginFrame(DynamicVisual.Context context) {
        transformHead(context.partialTick());
    }

    private void transformHead(float partialTick) {
        var pressing = blockEntity.getPressingBehaviour();
        float offset = pressing.getRenderedHeadOffset(partialTick) * pressing.mode.headOffset;
        head.position(getVisualPosition()).translatePosition(0, -offset, 0).setChanged();
    }

    @Override
    public void updateLight(float partialTick) {
        super.updateLight(partialTick);
        relight(head);
    }

    @Override
    protected void _delete() {
        super._delete();
        head.delete();
    }

    @Override
    public void collectCrumblingInstances(Consumer<Instance> consumer) {
        super.collectCrumblingInstances(consumer);
        consumer.accept(head);
    }
}
