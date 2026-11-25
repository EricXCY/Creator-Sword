package com.erix.creatorsword.block.heavy_core_press;

import com.simibubi.create.content.kinetics.press.MechanicalPressBlock;
import com.simibubi.create.content.kinetics.press.MechanicalPressBlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;

public class HeavyCorePressBlock extends MechanicalPressBlock {
    public HeavyCorePressBlock(Properties properties) {
        super(properties);
    }

    @Override
    public BlockEntityType<? extends MechanicalPressBlockEntity> getBlockEntityType() {
        return HeavyCorePressBlocks.HEAVY_CORE_PRESS_ENTITY.get();
    }
}
